.class public final Landroidx/compose/material3/o20;
.super Ljava/lang/Object;
.source "Switch.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,631:1\n646#2:632\n635#2:633\n646#2:634\n635#2:635\n646#2:636\n635#2:637\n646#2:638\n635#2:639\n646#2:640\n635#2:641\n646#2:642\n635#2:643\n646#2:644\n635#2:645\n646#2:646\n635#2:647\n646#2:648\n635#2:649\n646#2:650\n635#2:651\n646#2:652\n635#2:653\n646#2:654\n635#2:655\n646#2:656\n635#2:657\n646#2:658\n635#2:659\n646#2:660\n635#2:661\n646#2:662\n635#2:663\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchColors\n*L\n504#1:632\n504#1:633\n505#1:634\n505#1:635\n506#1:636\n506#1:637\n507#1:638\n507#1:639\n508#1:640\n508#1:641\n509#1:642\n509#1:643\n510#1:644\n510#1:645\n511#1:646\n511#1:647\n512#1:648\n512#1:649\n513#1:650\n513#1:651\n514#1:652\n514#1:653\n515#1:654\n515#1:655\n516#1:656\n516#1:657\n517#1:658\n517#1:659\n518#1:660\n518#1:661\n519#1:662\n519#1:663\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0016\u0008\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u00ad\u0001\u0010\u0015\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00022\u0008\u0008\u0002\u0010\t\u001a\u00020\u00022\u0008\u0008\u0002\u0010\n\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00022\u0008\u0008\u0002\u0010\r\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u001bJ\u001a\u0010 \u001a\u00020\u00172\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010%\u001a\u0004\u0008&\u0010\'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010%\u001a\u0004\u0008(\u0010\'R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010%\u001a\u0004\u0008*\u0010\'R\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010%\u001a\u0004\u0008+\u0010\'R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010%\u001a\u0004\u0008,\u0010\'R\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010%\u001a\u0004\u0008-\u0010\'R\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010%\u001a\u0004\u0008.\u0010\'R\u0017\u0010\n\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010%\u001a\u0004\u00080\u0010\'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00081\u0010%\u001a\u0004\u00082\u0010\'R\u0017\u0010\u000c\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00082\u0010%\u001a\u0004\u00083\u0010\'R\u0017\u0010\r\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00083\u0010%\u001a\u0004\u0008/\u0010\'R\u0017\u0010\u000e\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00084\u0010%\u001a\u0004\u00081\u0010\'R\u0017\u0010\u000f\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00085\u0010%\u001a\u0004\u00086\u0010\'R\u0017\u0010\u0010\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00086\u0010%\u001a\u0004\u00087\u0010\'R\u0017\u0010\u0011\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00087\u0010%\u001a\u0004\u00084\u0010\'R\u0017\u0010\u0012\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010%\u001a\u0004\u00085\u0010\'\u00a8\u00068"
    }
    d2 = {
        "Landroidx/compose/material3/o20;",
        "",
        "Landroidx/compose/ui/graphics/h2;",
        "checkedThumbColor",
        "checkedTrackColor",
        "checkedBorderColor",
        "checkedIconColor",
        "uncheckedThumbColor",
        "uncheckedTrackColor",
        "uncheckedBorderColor",
        "uncheckedIconColor",
        "disabledCheckedThumbColor",
        "disabledCheckedTrackColor",
        "disabledCheckedBorderColor",
        "disabledCheckedIconColor",
        "disabledUncheckedThumbColor",
        "disabledUncheckedTrackColor",
        "disabledUncheckedBorderColor",
        "disabledUncheckedIconColor",
        "<init>",
        "(JJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "b",
        "(JJJJJJJJJJJJJJJJ)Landroidx/compose/material3/o20;",
        "",
        "enabled",
        "checked",
        "u",
        "(ZZ)J",
        "v",
        "a",
        "t",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "J",
        "f",
        "()J",
        "g",
        "c",
        "d",
        "e",
        "r",
        "s",
        "p",
        "h",
        "q",
        "i",
        "j",
        "k",
        "l",
        "m",
        "n",
        "o",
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
        "SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,631:1\n646#2:632\n635#2:633\n646#2:634\n635#2:635\n646#2:636\n635#2:637\n646#2:638\n635#2:639\n646#2:640\n635#2:641\n646#2:642\n635#2:643\n646#2:644\n635#2:645\n646#2:646\n635#2:647\n646#2:648\n635#2:649\n646#2:650\n635#2:651\n646#2:652\n635#2:653\n646#2:654\n635#2:655\n646#2:656\n635#2:657\n646#2:658\n635#2:659\n646#2:660\n635#2:661\n646#2:662\n635#2:663\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchColors\n*L\n504#1:632\n504#1:633\n505#1:634\n505#1:635\n506#1:636\n506#1:637\n507#1:638\n507#1:639\n508#1:640\n508#1:641\n509#1:642\n509#1:643\n510#1:644\n510#1:645\n511#1:646\n511#1:647\n512#1:648\n512#1:649\n513#1:650\n513#1:651\n514#1:652\n514#1:653\n515#1:654\n515#1:655\n516#1:656\n516#1:657\n517#1:658\n517#1:659\n518#1:660\n518#1:661\n519#1:662\n519#1:663\n*E\n"
    }
.end annotation


# static fields
.field public static final q:I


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

.field private final m:J

.field private final n:J

.field private final o:J

.field private final p:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JJJJJJJJJJJJJJJJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/material3/o20;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/material3/o20;->b:J

    .line 5
    iput-wide p5, p0, Landroidx/compose/material3/o20;->c:J

    .line 6
    iput-wide p7, p0, Landroidx/compose/material3/o20;->d:J

    .line 7
    iput-wide p9, p0, Landroidx/compose/material3/o20;->e:J

    .line 8
    iput-wide p11, p0, Landroidx/compose/material3/o20;->f:J

    .line 9
    iput-wide p13, p0, Landroidx/compose/material3/o20;->g:J

    move-wide p1, p15

    .line 10
    iput-wide p1, p0, Landroidx/compose/material3/o20;->h:J

    move-wide/from16 p1, p17

    .line 11
    iput-wide p1, p0, Landroidx/compose/material3/o20;->i:J

    move-wide/from16 p1, p19

    .line 12
    iput-wide p1, p0, Landroidx/compose/material3/o20;->j:J

    move-wide/from16 p1, p21

    .line 13
    iput-wide p1, p0, Landroidx/compose/material3/o20;->k:J

    move-wide/from16 p1, p23

    .line 14
    iput-wide p1, p0, Landroidx/compose/material3/o20;->l:J

    move-wide/from16 p1, p25

    .line 15
    iput-wide p1, p0, Landroidx/compose/material3/o20;->m:J

    move-wide/from16 p1, p27

    .line 16
    iput-wide p1, p0, Landroidx/compose/material3/o20;->n:J

    move-wide/from16 p1, p29

    .line 17
    iput-wide p1, p0, Landroidx/compose/material3/o20;->o:J

    move-wide/from16 p1, p31

    .line 18
    iput-wide p1, p0, Landroidx/compose/material3/o20;->p:J

    return-void
.end method

.method public synthetic constructor <init>(JJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p32}, Landroidx/compose/material3/o20;-><init>(JJJJJJJJJJJJJJJJ)V

    return-void
.end method

.method public static synthetic c(Landroidx/compose/material3/o20;JJJJJJJJJJJJJJJJILjava/lang/Object;)Landroidx/compose/material3/o20;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p33

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/material3/o20;->a:J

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
    iget-wide v4, v0, Landroidx/compose/material3/o20;->b:J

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
    iget-wide v6, v0, Landroidx/compose/material3/o20;->c:J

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
    iget-wide v8, v0, Landroidx/compose/material3/o20;->d:J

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
    iget-wide v10, v0, Landroidx/compose/material3/o20;->e:J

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
    iget-wide v12, v0, Landroidx/compose/material3/o20;->f:J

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
    iget-wide v14, v0, Landroidx/compose/material3/o20;->g:J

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
    iget-wide v2, v0, Landroidx/compose/material3/o20;->h:J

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
    iget-wide v2, v0, Landroidx/compose/material3/o20;->i:J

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
    iget-wide v2, v0, Landroidx/compose/material3/o20;->j:J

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
    iget-wide v2, v0, Landroidx/compose/material3/o20;->k:J

    .line 109
    goto :goto_a

    .line 110
    :cond_a
    move-wide/from16 v2, p21

    .line 112
    :goto_a
    move-wide/from16 p7, v2

    .line 114
    and-int/lit16 v2, v1, 0x800

    .line 116
    if-eqz v2, :cond_b

    .line 118
    iget-wide v2, v0, Landroidx/compose/material3/o20;->l:J

    .line 120
    goto :goto_b

    .line 121
    :cond_b
    move-wide/from16 v2, p23

    .line 123
    :goto_b
    move-wide/from16 p9, v2

    .line 125
    and-int/lit16 v2, v1, 0x1000

    .line 127
    if-eqz v2, :cond_c

    .line 129
    iget-wide v2, v0, Landroidx/compose/material3/o20;->m:J

    .line 131
    goto :goto_c

    .line 132
    :cond_c
    move-wide/from16 v2, p25

    .line 134
    :goto_c
    move-wide/from16 p11, v2

    .line 136
    and-int/lit16 v2, v1, 0x2000

    .line 138
    if-eqz v2, :cond_d

    .line 140
    iget-wide v2, v0, Landroidx/compose/material3/o20;->n:J

    .line 142
    goto :goto_d

    .line 143
    :cond_d
    move-wide/from16 v2, p27

    .line 145
    :goto_d
    move-wide/from16 p13, v2

    .line 147
    and-int/lit16 v2, v1, 0x4000

    .line 149
    if-eqz v2, :cond_e

    .line 151
    iget-wide v2, v0, Landroidx/compose/material3/o20;->o:J

    .line 153
    goto :goto_e

    .line 154
    :cond_e
    move-wide/from16 v2, p29

    .line 156
    :goto_e
    const v18, 0x8000

    .line 159
    and-int v1, v1, v18

    .line 161
    if-eqz v1, :cond_f

    .line 163
    move-wide/from16 p15, v2

    .line 165
    iget-wide v1, v0, Landroidx/compose/material3/o20;->p:J

    .line 167
    move-wide/from16 p30, p15

    .line 169
    move-wide/from16 p32, v1

    .line 171
    move-wide/from16 p18, p3

    .line 173
    move-wide/from16 p20, p5

    .line 175
    move-wide/from16 p22, p7

    .line 177
    move-wide/from16 p24, p9

    .line 179
    move-wide/from16 p26, p11

    .line 181
    move-wide/from16 p28, p13

    .line 183
    move-wide/from16 p4, v4

    .line 185
    move-wide/from16 p6, v6

    .line 187
    move-wide/from16 p8, v8

    .line 189
    move-wide/from16 p10, v10

    .line 191
    move-wide/from16 p12, v12

    .line 193
    move-wide/from16 p14, v14

    .line 195
    move-wide/from16 p16, p1

    .line 197
    move-object/from16 p1, v0

    .line 199
    :goto_f
    move-wide/from16 p2, v16

    .line 201
    goto :goto_10

    .line 202
    :cond_f
    move-wide/from16 p32, p31

    .line 204
    move-wide/from16 p30, v2

    .line 206
    move-wide/from16 p16, p1

    .line 208
    move-wide/from16 p18, p3

    .line 210
    move-wide/from16 p20, p5

    .line 212
    move-wide/from16 p22, p7

    .line 214
    move-wide/from16 p24, p9

    .line 216
    move-wide/from16 p26, p11

    .line 218
    move-wide/from16 p28, p13

    .line 220
    move-object/from16 p1, v0

    .line 222
    move-wide/from16 p4, v4

    .line 224
    move-wide/from16 p6, v6

    .line 226
    move-wide/from16 p8, v8

    .line 228
    move-wide/from16 p10, v10

    .line 230
    move-wide/from16 p12, v12

    .line 232
    move-wide/from16 p14, v14

    .line 234
    goto :goto_f

    .line 235
    :goto_10
    invoke-virtual/range {p1 .. p33}, Landroidx/compose/material3/o20;->b(JJJJJJJJJJJJJJJJ)Landroidx/compose/material3/o20;

    .line 238
    move-result-object v0

    .line 239
    return-object v0
.end method


# virtual methods
.method public final a(ZZ)J
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/o20;->c:J

    .line 7
    return-wide p1

    .line 8
    :cond_0
    iget-wide p1, p0, Landroidx/compose/material3/o20;->g:J

    .line 10
    return-wide p1

    .line 11
    :cond_1
    if-eqz p2, :cond_2

    .line 13
    iget-wide p1, p0, Landroidx/compose/material3/o20;->k:J

    .line 15
    return-wide p1

    .line 16
    :cond_2
    iget-wide p1, p0, Landroidx/compose/material3/o20;->o:J

    .line 18
    return-wide p1
.end method

.method public final b(JJJJJJJJJJJJJJJJ)Landroidx/compose/material3/o20;
    .locals 38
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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->a:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->b:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->c:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->d:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->e:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->f:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->g:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->h:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->i:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->j:J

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
    iget-wide v3, v0, Landroidx/compose/material3/o20;->k:J

    .line 119
    move-wide/from16 v26, v3

    .line 121
    :goto_a
    cmp-long v3, p23, v1

    .line 123
    if-eqz v3, :cond_b

    .line 125
    move-wide/from16 v28, p23

    .line 127
    goto :goto_b

    .line 128
    :cond_b
    iget-wide v3, v0, Landroidx/compose/material3/o20;->l:J

    .line 130
    move-wide/from16 v28, v3

    .line 132
    :goto_b
    cmp-long v3, p25, v1

    .line 134
    if-eqz v3, :cond_c

    .line 136
    move-wide/from16 v30, p25

    .line 138
    goto :goto_c

    .line 139
    :cond_c
    iget-wide v3, v0, Landroidx/compose/material3/o20;->m:J

    .line 141
    move-wide/from16 v30, v3

    .line 143
    :goto_c
    cmp-long v3, p27, v1

    .line 145
    if-eqz v3, :cond_d

    .line 147
    move-wide/from16 v32, p27

    .line 149
    goto :goto_d

    .line 150
    :cond_d
    iget-wide v3, v0, Landroidx/compose/material3/o20;->n:J

    .line 152
    move-wide/from16 v32, v3

    .line 154
    :goto_d
    cmp-long v3, p29, v1

    .line 156
    if-eqz v3, :cond_e

    .line 158
    move-wide/from16 v34, p29

    .line 160
    goto :goto_e

    .line 161
    :cond_e
    iget-wide v3, v0, Landroidx/compose/material3/o20;->o:J

    .line 163
    move-wide/from16 v34, v3

    .line 165
    :goto_e
    cmp-long v1, p31, v1

    .line 167
    if-eqz v1, :cond_f

    .line 169
    move-wide/from16 v36, p31

    .line 171
    goto :goto_f

    .line 172
    :cond_f
    iget-wide v1, v0, Landroidx/compose/material3/o20;->p:J

    .line 174
    move-wide/from16 v36, v1

    .line 176
    :goto_f
    new-instance v5, Landroidx/compose/material3/o20;

    .line 178
    invoke-direct/range {v5 .. v37}, Landroidx/compose/material3/o20;-><init>(JJJJJJJJJJJJJJJJ)V

    .line 181
    return-object v5
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->c:J

    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->d:J

    .line 3
    return-wide v0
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
    if-eqz p1, :cond_12

    .line 8
    instance-of v2, p1, Landroidx/compose/material3/o20;

    .line 10
    if-nez v2, :cond_1

    .line 12
    goto/16 :goto_0

    .line 14
    :cond_1
    iget-wide v2, p0, Landroidx/compose/material3/o20;->a:J

    .line 16
    check-cast p1, Landroidx/compose/material3/o20;

    .line 18
    iget-wide v4, p1, Landroidx/compose/material3/o20;->a:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->b:J

    .line 29
    iget-wide v4, p1, Landroidx/compose/material3/o20;->b:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->c:J

    .line 40
    iget-wide v4, p1, Landroidx/compose/material3/o20;->c:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->d:J

    .line 51
    iget-wide v4, p1, Landroidx/compose/material3/o20;->d:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->e:J

    .line 62
    iget-wide v4, p1, Landroidx/compose/material3/o20;->e:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->f:J

    .line 73
    iget-wide v4, p1, Landroidx/compose/material3/o20;->f:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->g:J

    .line 84
    iget-wide v4, p1, Landroidx/compose/material3/o20;->g:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->h:J

    .line 95
    iget-wide v4, p1, Landroidx/compose/material3/o20;->h:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->i:J

    .line 106
    iget-wide v4, p1, Landroidx/compose/material3/o20;->i:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->j:J

    .line 117
    iget-wide v4, p1, Landroidx/compose/material3/o20;->j:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->k:J

    .line 128
    iget-wide v4, p1, Landroidx/compose/material3/o20;->k:J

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
    iget-wide v2, p0, Landroidx/compose/material3/o20;->l:J

    .line 139
    iget-wide v4, p1, Landroidx/compose/material3/o20;->l:J

    .line 141
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 144
    move-result v2

    .line 145
    if-nez v2, :cond_d

    .line 147
    return v1

    .line 148
    :cond_d
    iget-wide v2, p0, Landroidx/compose/material3/o20;->m:J

    .line 150
    iget-wide v4, p1, Landroidx/compose/material3/o20;->m:J

    .line 152
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_e

    .line 158
    return v1

    .line 159
    :cond_e
    iget-wide v2, p0, Landroidx/compose/material3/o20;->n:J

    .line 161
    iget-wide v4, p1, Landroidx/compose/material3/o20;->n:J

    .line 163
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 166
    move-result v2

    .line 167
    if-nez v2, :cond_f

    .line 169
    return v1

    .line 170
    :cond_f
    iget-wide v2, p0, Landroidx/compose/material3/o20;->o:J

    .line 172
    iget-wide v4, p1, Landroidx/compose/material3/o20;->o:J

    .line 174
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 177
    move-result v2

    .line 178
    if-nez v2, :cond_10

    .line 180
    return v1

    .line 181
    :cond_10
    iget-wide v2, p0, Landroidx/compose/material3/o20;->p:J

    .line 183
    iget-wide v4, p1, Landroidx/compose/material3/o20;->p:J

    .line 185
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 188
    move-result p1

    .line 189
    if-nez p1, :cond_11

    .line 191
    return v1

    .line 192
    :cond_11
    return v0

    .line 193
    :cond_12
    :goto_0
    return v1
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->a:J

    .line 3
    return-wide v0
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->b:J

    .line 3
    return-wide v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->k:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->a:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/material3/o20;->b:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Landroidx/compose/material3/o20;->c:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Landroidx/compose/material3/o20;->d:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Landroidx/compose/material3/o20;->e:J

    .line 30
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 33
    move-result v0

    .line 34
    iget-wide v2, p0, Landroidx/compose/material3/o20;->f:J

    .line 36
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 39
    move-result v0

    .line 40
    iget-wide v2, p0, Landroidx/compose/material3/o20;->g:J

    .line 42
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 45
    move-result v0

    .line 46
    iget-wide v2, p0, Landroidx/compose/material3/o20;->h:J

    .line 48
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 51
    move-result v0

    .line 52
    iget-wide v2, p0, Landroidx/compose/material3/o20;->i:J

    .line 54
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 57
    move-result v0

    .line 58
    iget-wide v2, p0, Landroidx/compose/material3/o20;->j:J

    .line 60
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 63
    move-result v0

    .line 64
    iget-wide v2, p0, Landroidx/compose/material3/o20;->k:J

    .line 66
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 69
    move-result v0

    .line 70
    iget-wide v2, p0, Landroidx/compose/material3/o20;->l:J

    .line 72
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 75
    move-result v0

    .line 76
    iget-wide v2, p0, Landroidx/compose/material3/o20;->m:J

    .line 78
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 81
    move-result v0

    .line 82
    iget-wide v2, p0, Landroidx/compose/material3/o20;->n:J

    .line 84
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 87
    move-result v0

    .line 88
    iget-wide v2, p0, Landroidx/compose/material3/o20;->o:J

    .line 90
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 93
    move-result v0

    .line 94
    iget-wide v1, p0, Landroidx/compose/material3/o20;->p:J

    .line 96
    invoke-static {v1, v2}, Lkotlin/ULong;->u(J)I

    .line 99
    move-result v1

    .line 100
    add-int/2addr v1, v0

    .line 101
    return v1
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->l:J

    .line 3
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->i:J

    .line 3
    return-wide v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->j:J

    .line 3
    return-wide v0
.end method

.method public final l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->o:J

    .line 3
    return-wide v0
.end method

.method public final m()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->p:J

    .line 3
    return-wide v0
.end method

.method public final n()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->m:J

    .line 3
    return-wide v0
.end method

.method public final o()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->n:J

    .line 3
    return-wide v0
.end method

.method public final p()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->g:J

    .line 3
    return-wide v0
.end method

.method public final q()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->h:J

    .line 3
    return-wide v0
.end method

.method public final r()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->e:J

    .line 3
    return-wide v0
.end method

.method public final s()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/o20;->f:J

    .line 3
    return-wide v0
.end method

.method public final t(ZZ)J
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/o20;->d:J

    .line 7
    return-wide p1

    .line 8
    :cond_0
    iget-wide p1, p0, Landroidx/compose/material3/o20;->h:J

    .line 10
    return-wide p1

    .line 11
    :cond_1
    if-eqz p2, :cond_2

    .line 13
    iget-wide p1, p0, Landroidx/compose/material3/o20;->l:J

    .line 15
    return-wide p1

    .line 16
    :cond_2
    iget-wide p1, p0, Landroidx/compose/material3/o20;->p:J

    .line 18
    return-wide p1
.end method

.method public final u(ZZ)J
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/o20;->a:J

    .line 7
    return-wide p1

    .line 8
    :cond_0
    iget-wide p1, p0, Landroidx/compose/material3/o20;->e:J

    .line 10
    return-wide p1

    .line 11
    :cond_1
    if-eqz p2, :cond_2

    .line 13
    iget-wide p1, p0, Landroidx/compose/material3/o20;->i:J

    .line 15
    return-wide p1

    .line 16
    :cond_2
    iget-wide p1, p0, Landroidx/compose/material3/o20;->m:J

    .line 18
    return-wide p1
.end method

.method public final v(ZZ)J
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/o20;->b:J

    .line 7
    return-wide p1

    .line 8
    :cond_0
    iget-wide p1, p0, Landroidx/compose/material3/o20;->f:J

    .line 10
    return-wide p1

    .line 11
    :cond_1
    if-eqz p2, :cond_2

    .line 13
    iget-wide p1, p0, Landroidx/compose/material3/o20;->j:J

    .line 15
    return-wide p1

    .line 16
    :cond_2
    iget-wide p1, p0, Landroidx/compose/material3/o20;->n:J

    .line 18
    return-wide p1
.end method
