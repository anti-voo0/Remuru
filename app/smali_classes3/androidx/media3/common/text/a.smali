.class public final Landroidx/media3/common/text/a;
.super Ljava/lang/Object;
.source "Cue.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/text/a$c;,
        Landroidx/media3/common/text/a$f;,
        Landroidx/media3/common/text/a$e;,
        Landroidx/media3/common/text/a$d;,
        Landroidx/media3/common/text/a$b;
    }
.end annotation


# static fields
.field public static final A:I = 0x0

.field public static final B:I = 0x1

.field public static final C:I = 0x2

.field public static final D:I = 0x1

.field public static final E:I = 0x2

.field private static final F:Ljava/lang/String;

.field private static final G:Ljava/lang/String;

.field private static final H:Ljava/lang/String;

.field private static final I:Ljava/lang/String;

.field private static final J:Ljava/lang/String;

.field private static final K:Ljava/lang/String;

.field private static final L:Ljava/lang/String;

.field private static final M:Ljava/lang/String;

.field private static final N:Ljava/lang/String;

.field private static final O:Ljava/lang/String;

.field private static final P:Ljava/lang/String;

.field private static final Q:Ljava/lang/String;

.field private static final R:Ljava/lang/String;

.field private static final S:Ljava/lang/String;

.field private static final T:Ljava/lang/String;

.field private static final U:Ljava/lang/String;

.field private static final V:Ljava/lang/String;

.field private static final W:Ljava/lang/String;

.field private static final X:Ljava/lang/String;

.field private static final Y:Ljava/lang/String;

.field public static final s:Landroidx/media3/common/text/a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final t:F = -3.4028235E38f

.field public static final u:I = -0x80000000

.field public static final v:I = 0x0

.field public static final w:I = 0x1

.field public static final x:I = 0x2

.field public static final y:I = 0x0

.field public static final z:I = 0x1


# instance fields
.field public final a:Ljava/lang/CharSequence;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final b:Landroid/text/Layout$Alignment;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final c:Landroid/text/Layout$Alignment;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final d:Landroid/graphics/Bitmap;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final e:F

.field public final f:I

.field public final g:I

.field public final h:F

.field public final i:I

.field public final j:F

.field public final k:F

.field public final l:Z

.field public final m:I

.field public final n:I

.field public final o:F

.field public final p:I

.field public final q:F

.field public final r:I
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/text/a$c;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/text/a$c;-><init>()V

    .line 6
    const-string v1, ""

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->B(Ljava/lang/CharSequence;)Landroidx/media3/common/text/a$c;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/common/text/a;->s:Landroidx/media3/common/text/a;

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-static {v0}, Landroidx/media3/common/util/r1;->k1(I)Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/media3/common/text/a;->F:Ljava/lang/String;

    .line 24
    const/16 v0, 0x11

    .line 26
    const/16 v1, 0x24

    .line 28
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Landroidx/media3/common/text/a;->G:Ljava/lang/String;

    .line 34
    const/4 v0, 0x1

    .line 35
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Landroidx/media3/common/text/a;->H:Ljava/lang/String;

    .line 41
    const/4 v0, 0x2

    .line 42
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Landroidx/media3/common/text/a;->I:Ljava/lang/String;

    .line 48
    const/4 v0, 0x3

    .line 49
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Landroidx/media3/common/text/a;->J:Ljava/lang/String;

    .line 55
    const/16 v0, 0x12

    .line 57
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Landroidx/media3/common/text/a;->K:Ljava/lang/String;

    .line 63
    const/4 v0, 0x4

    .line 64
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Landroidx/media3/common/text/a;->L:Ljava/lang/String;

    .line 70
    const/4 v0, 0x5

    .line 71
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Landroidx/media3/common/text/a;->M:Ljava/lang/String;

    .line 77
    const/4 v0, 0x6

    .line 78
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 81
    move-result-object v0

    .line 82
    sput-object v0, Landroidx/media3/common/text/a;->N:Ljava/lang/String;

    .line 84
    const/4 v0, 0x7

    .line 85
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Landroidx/media3/common/text/a;->O:Ljava/lang/String;

    .line 91
    const/16 v0, 0x8

    .line 93
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 96
    move-result-object v0

    .line 97
    sput-object v0, Landroidx/media3/common/text/a;->P:Ljava/lang/String;

    .line 99
    const/16 v0, 0x9

    .line 101
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 104
    move-result-object v0

    .line 105
    sput-object v0, Landroidx/media3/common/text/a;->Q:Ljava/lang/String;

    .line 107
    const/16 v0, 0xa

    .line 109
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 112
    move-result-object v0

    .line 113
    sput-object v0, Landroidx/media3/common/text/a;->R:Ljava/lang/String;

    .line 115
    const/16 v0, 0xb

    .line 117
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 120
    move-result-object v0

    .line 121
    sput-object v0, Landroidx/media3/common/text/a;->S:Ljava/lang/String;

    .line 123
    const/16 v0, 0xc

    .line 125
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 128
    move-result-object v0

    .line 129
    sput-object v0, Landroidx/media3/common/text/a;->T:Ljava/lang/String;

    .line 131
    const/16 v0, 0xd

    .line 133
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 136
    move-result-object v0

    .line 137
    sput-object v0, Landroidx/media3/common/text/a;->U:Ljava/lang/String;

    .line 139
    const/16 v0, 0xe

    .line 141
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 144
    move-result-object v0

    .line 145
    sput-object v0, Landroidx/media3/common/text/a;->V:Ljava/lang/String;

    .line 147
    const/16 v0, 0xf

    .line 149
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 152
    move-result-object v0

    .line 153
    sput-object v0, Landroidx/media3/common/text/a;->W:Ljava/lang/String;

    .line 155
    const/16 v0, 0x10

    .line 157
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 160
    move-result-object v0

    .line 161
    sput-object v0, Landroidx/media3/common/text/a;->X:Ljava/lang/String;

    .line 163
    const/16 v0, 0x13

    .line 165
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 168
    move-result-object v0

    .line 169
    sput-object v0, Landroidx/media3/common/text/a;->Y:Ljava/lang/String;

    .line 171
    return-void
.end method

.method private constructor <init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;Landroid/text/Layout$Alignment;Landroid/graphics/Bitmap;FIIFIIFFFZIIFI)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroid/text/Layout$Alignment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/text/Layout$Alignment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 3
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_0
    if-nez p4, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 4
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 5
    :goto_1
    instance-of v0, p1, Landroid/text/Spanned;

    if-eqz v0, :cond_2

    .line 6
    invoke-static {p1}, Landroid/text/SpannedString;->valueOf(Ljava/lang/CharSequence;)Landroid/text/SpannedString;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    goto :goto_2

    :cond_2
    if-eqz p1, :cond_3

    .line 7
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 9
    :goto_2
    iput-object p2, p0, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 10
    iput-object p3, p0, Landroidx/media3/common/text/a;->c:Landroid/text/Layout$Alignment;

    .line 11
    iput-object p4, p0, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 12
    iput p5, p0, Landroidx/media3/common/text/a;->e:F

    .line 13
    iput p6, p0, Landroidx/media3/common/text/a;->f:I

    .line 14
    iput p7, p0, Landroidx/media3/common/text/a;->g:I

    .line 15
    iput p8, p0, Landroidx/media3/common/text/a;->h:F

    .line 16
    iput p9, p0, Landroidx/media3/common/text/a;->i:I

    .line 17
    iput p12, p0, Landroidx/media3/common/text/a;->j:F

    .line 18
    iput p13, p0, Landroidx/media3/common/text/a;->k:F

    .line 19
    iput-boolean p14, p0, Landroidx/media3/common/text/a;->l:Z

    move/from16 p1, p15

    .line 20
    iput p1, p0, Landroidx/media3/common/text/a;->m:I

    .line 21
    iput p10, p0, Landroidx/media3/common/text/a;->n:I

    .line 22
    iput p11, p0, Landroidx/media3/common/text/a;->o:F

    move/from16 p1, p16

    .line 23
    iput p1, p0, Landroidx/media3/common/text/a;->p:I

    move/from16 p1, p17

    .line 24
    iput p1, p0, Landroidx/media3/common/text/a;->q:F

    move/from16 p1, p18

    .line 25
    iput p1, p0, Landroidx/media3/common/text/a;->r:I

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;Landroid/text/Layout$Alignment;Landroid/graphics/Bitmap;FIIFIIFFFZIIFILandroidx/media3/common/text/a$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p18}, Landroidx/media3/common/text/a;-><init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;Landroid/text/Layout$Alignment;Landroid/graphics/Bitmap;FIIFIIFFFZIIFI)V

    return-void
.end method

.method public static b(Landroid/os/Bundle;)Landroidx/media3/common/text/a;
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/text/a$c;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/text/a$c;-><init>()V

    .line 6
    sget-object v1, Landroidx/media3/common/text/a;->F:Ljava/lang/String;

    .line 8
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->B(Ljava/lang/CharSequence;)Landroidx/media3/common/text/a$c;

    .line 18
    sget-object v3, Landroidx/media3/common/text/a;->G:Ljava/lang/String;

    .line 20
    invoke-virtual {p0, v3}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 23
    move-result-object v3

    .line 24
    if-eqz v3, :cond_1

    .line 26
    invoke-static {v1}, Landroid/text/SpannableString;->valueOf(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 33
    move-result v4

    .line 34
    move v5, v2

    .line 35
    :goto_0
    if-ge v5, v4, :cond_0

    .line 37
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v6

    .line 41
    add-int/lit8 v5, v5, 0x1

    .line 43
    check-cast v6, Landroid/os/Bundle;

    .line 45
    invoke-static {v6, v1}, Landroidx/media3/common/text/f;->c(Landroid/os/Bundle;Landroid/text/Spannable;)V

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->B(Ljava/lang/CharSequence;)Landroidx/media3/common/text/a$c;

    .line 52
    :cond_1
    sget-object v1, Landroidx/media3/common/text/a;->H:Ljava/lang/String;

    .line 54
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Landroid/text/Layout$Alignment;

    .line 60
    if-eqz v1, :cond_2

    .line 62
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->C(Landroid/text/Layout$Alignment;)Landroidx/media3/common/text/a$c;

    .line 65
    :cond_2
    sget-object v1, Landroidx/media3/common/text/a;->I:Ljava/lang/String;

    .line 67
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Landroid/text/Layout$Alignment;

    .line 73
    if-eqz v1, :cond_3

    .line 75
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->w(Landroid/text/Layout$Alignment;)Landroidx/media3/common/text/a$c;

    .line 78
    :cond_3
    sget-object v1, Landroidx/media3/common/text/a;->J:Ljava/lang/String;

    .line 80
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Landroid/graphics/Bitmap;

    .line 86
    if-eqz v1, :cond_4

    .line 88
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->s(Landroid/graphics/Bitmap;)Landroidx/media3/common/text/a$c;

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    sget-object v1, Landroidx/media3/common/text/a;->K:Ljava/lang/String;

    .line 94
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_5

    .line 100
    array-length v3, v1

    .line 101
    invoke-static {v1, v2, v3}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->s(Landroid/graphics/Bitmap;)Landroidx/media3/common/text/a$c;

    .line 108
    :cond_5
    :goto_1
    sget-object v1, Landroidx/media3/common/text/a;->L:Ljava/lang/String;

    .line 110
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_6

    .line 116
    sget-object v3, Landroidx/media3/common/text/a;->M:Ljava/lang/String;

    .line 118
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_6

    .line 124
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 127
    move-result v1

    .line 128
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 131
    move-result v3

    .line 132
    invoke-virtual {v0, v1, v3}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 135
    :cond_6
    sget-object v1, Landroidx/media3/common/text/a;->N:Ljava/lang/String;

    .line 137
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_7

    .line 143
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 146
    move-result v1

    .line 147
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 150
    :cond_7
    sget-object v1, Landroidx/media3/common/text/a;->O:Ljava/lang/String;

    .line 152
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_8

    .line 158
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 161
    move-result v1

    .line 162
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->x(F)Landroidx/media3/common/text/a$c;

    .line 165
    :cond_8
    sget-object v1, Landroidx/media3/common/text/a;->P:Ljava/lang/String;

    .line 167
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 170
    move-result v3

    .line 171
    if-eqz v3, :cond_9

    .line 173
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 176
    move-result v1

    .line 177
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 180
    :cond_9
    sget-object v1, Landroidx/media3/common/text/a;->R:Ljava/lang/String;

    .line 182
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 185
    move-result v3

    .line 186
    if-eqz v3, :cond_a

    .line 188
    sget-object v3, Landroidx/media3/common/text/a;->Q:Ljava/lang/String;

    .line 190
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_a

    .line 196
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 199
    move-result v1

    .line 200
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 203
    move-result v3

    .line 204
    invoke-virtual {v0, v1, v3}, Landroidx/media3/common/text/a$c;->D(FI)Landroidx/media3/common/text/a$c;

    .line 207
    :cond_a
    sget-object v1, Landroidx/media3/common/text/a;->S:Ljava/lang/String;

    .line 209
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_b

    .line 215
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 218
    move-result v1

    .line 219
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->A(F)Landroidx/media3/common/text/a$c;

    .line 222
    :cond_b
    sget-object v1, Landroidx/media3/common/text/a;->T:Ljava/lang/String;

    .line 224
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 227
    move-result v3

    .line 228
    if-eqz v3, :cond_c

    .line 230
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 233
    move-result v1

    .line 234
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->t(F)Landroidx/media3/common/text/a$c;

    .line 237
    :cond_c
    sget-object v1, Landroidx/media3/common/text/a;->U:Ljava/lang/String;

    .line 239
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 242
    move-result v3

    .line 243
    if-eqz v3, :cond_d

    .line 245
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 248
    move-result v1

    .line 249
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->F(I)Landroidx/media3/common/text/a$c;

    .line 252
    :cond_d
    sget-object v1, Landroidx/media3/common/text/a;->V:Ljava/lang/String;

    .line 254
    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 257
    move-result v1

    .line 258
    if-nez v1, :cond_e

    .line 260
    invoke-virtual {v0}, Landroidx/media3/common/text/a$c;->b()Landroidx/media3/common/text/a$c;

    .line 263
    :cond_e
    sget-object v1, Landroidx/media3/common/text/a;->W:Ljava/lang/String;

    .line 265
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 268
    move-result v2

    .line 269
    if-eqz v2, :cond_f

    .line 271
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 274
    move-result v1

    .line 275
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->E(I)Landroidx/media3/common/text/a$c;

    .line 278
    :cond_f
    sget-object v1, Landroidx/media3/common/text/a;->X:Ljava/lang/String;

    .line 280
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_10

    .line 286
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 289
    move-result v1

    .line 290
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->z(F)Landroidx/media3/common/text/a$c;

    .line 293
    :cond_10
    sget-object v1, Landroidx/media3/common/text/a;->Y:Ljava/lang/String;

    .line 295
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_11

    .line 301
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 304
    move-result p0

    .line 305
    invoke-virtual {v0, p0}, Landroidx/media3/common/text/a$c;->G(I)Landroidx/media3/common/text/a$c;

    .line 308
    :cond_11
    invoke-virtual {v0}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 311
    move-result-object p0

    .line 312
    return-object p0
.end method

.method private e()Landroid/os/Bundle;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 8
    if-eqz v1, :cond_0

    .line 10
    sget-object v2, Landroidx/media3/common/text/a;->F:Ljava/lang/String;

    .line 12
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 15
    iget-object v1, p0, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 17
    instance-of v2, v1, Landroid/text/Spanned;

    .line 19
    if-eqz v2, :cond_0

    .line 21
    check-cast v1, Landroid/text/Spanned;

    .line 23
    invoke-static {v1}, Landroidx/media3/common/text/f;->a(Landroid/text/Spanned;)Ljava/util/ArrayList;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 33
    sget-object v2, Landroidx/media3/common/text/a;->G:Ljava/lang/String;

    .line 35
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 38
    :cond_0
    sget-object v1, Landroidx/media3/common/text/a;->H:Ljava/lang/String;

    .line 40
    iget-object v2, p0, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 42
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 45
    sget-object v1, Landroidx/media3/common/text/a;->I:Ljava/lang/String;

    .line 47
    iget-object v2, p0, Landroidx/media3/common/text/a;->c:Landroid/text/Layout$Alignment;

    .line 49
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 52
    sget-object v1, Landroidx/media3/common/text/a;->L:Ljava/lang/String;

    .line 54
    iget v2, p0, Landroidx/media3/common/text/a;->e:F

    .line 56
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 59
    sget-object v1, Landroidx/media3/common/text/a;->M:Ljava/lang/String;

    .line 61
    iget v2, p0, Landroidx/media3/common/text/a;->f:I

    .line 63
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 66
    sget-object v1, Landroidx/media3/common/text/a;->N:Ljava/lang/String;

    .line 68
    iget v2, p0, Landroidx/media3/common/text/a;->g:I

    .line 70
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 73
    sget-object v1, Landroidx/media3/common/text/a;->O:Ljava/lang/String;

    .line 75
    iget v2, p0, Landroidx/media3/common/text/a;->h:F

    .line 77
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 80
    sget-object v1, Landroidx/media3/common/text/a;->P:Ljava/lang/String;

    .line 82
    iget v2, p0, Landroidx/media3/common/text/a;->i:I

    .line 84
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 87
    sget-object v1, Landroidx/media3/common/text/a;->Q:Ljava/lang/String;

    .line 89
    iget v2, p0, Landroidx/media3/common/text/a;->n:I

    .line 91
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 94
    sget-object v1, Landroidx/media3/common/text/a;->R:Ljava/lang/String;

    .line 96
    iget v2, p0, Landroidx/media3/common/text/a;->o:F

    .line 98
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 101
    sget-object v1, Landroidx/media3/common/text/a;->S:Ljava/lang/String;

    .line 103
    iget v2, p0, Landroidx/media3/common/text/a;->j:F

    .line 105
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 108
    sget-object v1, Landroidx/media3/common/text/a;->T:Ljava/lang/String;

    .line 110
    iget v2, p0, Landroidx/media3/common/text/a;->k:F

    .line 112
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 115
    sget-object v1, Landroidx/media3/common/text/a;->V:Ljava/lang/String;

    .line 117
    iget-boolean v2, p0, Landroidx/media3/common/text/a;->l:Z

    .line 119
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 122
    sget-object v1, Landroidx/media3/common/text/a;->U:Ljava/lang/String;

    .line 124
    iget v2, p0, Landroidx/media3/common/text/a;->m:I

    .line 126
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 129
    sget-object v1, Landroidx/media3/common/text/a;->W:Ljava/lang/String;

    .line 131
    iget v2, p0, Landroidx/media3/common/text/a;->p:I

    .line 133
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 136
    sget-object v1, Landroidx/media3/common/text/a;->X:Ljava/lang/String;

    .line 138
    iget v2, p0, Landroidx/media3/common/text/a;->q:F

    .line 140
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 143
    sget-object v1, Landroidx/media3/common/text/a;->Y:Ljava/lang/String;

    .line 145
    iget v2, p0, Landroidx/media3/common/text/a;->r:I

    .line 147
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 150
    return-object v0
.end method


# virtual methods
.method public a()Landroidx/media3/common/text/a$c;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/text/a$c;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/text/a$c;-><init>(Landroidx/media3/common/text/a;Landroidx/media3/common/text/a$a;)V

    .line 7
    return-object v0
.end method

.method public c()Landroid/os/Bundle;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/text/a;->e()Landroid/os/Bundle;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v2, Landroidx/media3/common/text/a;->J:Ljava/lang/String;

    .line 11
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 14
    :cond_0
    return-object v0
.end method

.method public d()Landroid/os/Bundle;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/text/a;->c()Landroid/os/Bundle;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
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
    if-eqz p1, :cond_3

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/common/text/a;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto/16 :goto_1

    .line 18
    :cond_1
    check-cast p1, Landroidx/media3/common/text/a;

    .line 20
    iget-object v2, p0, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 22
    iget-object v3, p1, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 24
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_3

    .line 30
    iget-object v2, p0, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 32
    iget-object v3, p1, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 34
    if-ne v2, v3, :cond_3

    .line 36
    iget-object v2, p0, Landroidx/media3/common/text/a;->c:Landroid/text/Layout$Alignment;

    .line 38
    iget-object v3, p1, Landroidx/media3/common/text/a;->c:Landroid/text/Layout$Alignment;

    .line 40
    if-ne v2, v3, :cond_3

    .line 42
    iget-object v2, p0, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 44
    if-nez v2, :cond_2

    .line 46
    iget-object v2, p1, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 48
    if-nez v2, :cond_3

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object v3, p1, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 53
    if-eqz v3, :cond_3

    .line 55
    invoke-virtual {v2, v3}, Landroid/graphics/Bitmap;->sameAs(Landroid/graphics/Bitmap;)Z

    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_3

    .line 61
    :goto_0
    iget v2, p0, Landroidx/media3/common/text/a;->e:F

    .line 63
    iget v3, p1, Landroidx/media3/common/text/a;->e:F

    .line 65
    cmpl-float v2, v2, v3

    .line 67
    if-nez v2, :cond_3

    .line 69
    iget v2, p0, Landroidx/media3/common/text/a;->f:I

    .line 71
    iget v3, p1, Landroidx/media3/common/text/a;->f:I

    .line 73
    if-ne v2, v3, :cond_3

    .line 75
    iget v2, p0, Landroidx/media3/common/text/a;->g:I

    .line 77
    iget v3, p1, Landroidx/media3/common/text/a;->g:I

    .line 79
    if-ne v2, v3, :cond_3

    .line 81
    iget v2, p0, Landroidx/media3/common/text/a;->h:F

    .line 83
    iget v3, p1, Landroidx/media3/common/text/a;->h:F

    .line 85
    cmpl-float v2, v2, v3

    .line 87
    if-nez v2, :cond_3

    .line 89
    iget v2, p0, Landroidx/media3/common/text/a;->i:I

    .line 91
    iget v3, p1, Landroidx/media3/common/text/a;->i:I

    .line 93
    if-ne v2, v3, :cond_3

    .line 95
    iget v2, p0, Landroidx/media3/common/text/a;->j:F

    .line 97
    iget v3, p1, Landroidx/media3/common/text/a;->j:F

    .line 99
    cmpl-float v2, v2, v3

    .line 101
    if-nez v2, :cond_3

    .line 103
    iget v2, p0, Landroidx/media3/common/text/a;->k:F

    .line 105
    iget v3, p1, Landroidx/media3/common/text/a;->k:F

    .line 107
    cmpl-float v2, v2, v3

    .line 109
    if-nez v2, :cond_3

    .line 111
    iget-boolean v2, p0, Landroidx/media3/common/text/a;->l:Z

    .line 113
    iget-boolean v3, p1, Landroidx/media3/common/text/a;->l:Z

    .line 115
    if-ne v2, v3, :cond_3

    .line 117
    iget v2, p0, Landroidx/media3/common/text/a;->m:I

    .line 119
    iget v3, p1, Landroidx/media3/common/text/a;->m:I

    .line 121
    if-ne v2, v3, :cond_3

    .line 123
    iget v2, p0, Landroidx/media3/common/text/a;->n:I

    .line 125
    iget v3, p1, Landroidx/media3/common/text/a;->n:I

    .line 127
    if-ne v2, v3, :cond_3

    .line 129
    iget v2, p0, Landroidx/media3/common/text/a;->o:F

    .line 131
    iget v3, p1, Landroidx/media3/common/text/a;->o:F

    .line 133
    cmpl-float v2, v2, v3

    .line 135
    if-nez v2, :cond_3

    .line 137
    iget v2, p0, Landroidx/media3/common/text/a;->p:I

    .line 139
    iget v3, p1, Landroidx/media3/common/text/a;->p:I

    .line 141
    if-ne v2, v3, :cond_3

    .line 143
    iget v2, p0, Landroidx/media3/common/text/a;->q:F

    .line 145
    iget v3, p1, Landroidx/media3/common/text/a;->q:F

    .line 147
    cmpl-float v2, v2, v3

    .line 149
    if-nez v2, :cond_3

    .line 151
    iget v2, p0, Landroidx/media3/common/text/a;->r:I

    .line 153
    iget p1, p1, Landroidx/media3/common/text/a;->r:I

    .line 155
    if-ne v2, p1, :cond_3

    .line 157
    return v0

    .line 158
    :cond_3
    :goto_1
    return v1
.end method

.method public f()Landroid/os/Bundle;
    .locals 5
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/text/a;->e()Landroid/os/Bundle;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 11
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 14
    iget-object v2, p0, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 16
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-virtual {v2, v3, v4, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 22
    move-result v2

    .line 23
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 26
    sget-object v2, Landroidx/media3/common/text/a;->K:Ljava/lang/String;

    .line 28
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 35
    :cond_0
    return-object v0
.end method

.method public hashCode()I
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 5
    iget-object v2, v0, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 7
    iget-object v3, v0, Landroidx/media3/common/text/a;->c:Landroid/text/Layout$Alignment;

    .line 9
    iget-object v4, v0, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 11
    iget v5, v0, Landroidx/media3/common/text/a;->e:F

    .line 13
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 16
    move-result-object v5

    .line 17
    iget v6, v0, Landroidx/media3/common/text/a;->f:I

    .line 19
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object v6

    .line 23
    iget v7, v0, Landroidx/media3/common/text/a;->g:I

    .line 25
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    move-result-object v7

    .line 29
    iget v8, v0, Landroidx/media3/common/text/a;->h:F

    .line 31
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    move-result-object v8

    .line 35
    iget v9, v0, Landroidx/media3/common/text/a;->i:I

    .line 37
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    move-result-object v9

    .line 41
    iget v10, v0, Landroidx/media3/common/text/a;->j:F

    .line 43
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 46
    move-result-object v10

    .line 47
    iget v11, v0, Landroidx/media3/common/text/a;->k:F

    .line 49
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 52
    move-result-object v11

    .line 53
    iget-boolean v12, v0, Landroidx/media3/common/text/a;->l:Z

    .line 55
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 58
    move-result-object v12

    .line 59
    iget v13, v0, Landroidx/media3/common/text/a;->m:I

    .line 61
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    move-result-object v13

    .line 65
    iget v14, v0, Landroidx/media3/common/text/a;->n:I

    .line 67
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    move-result-object v14

    .line 71
    iget v15, v0, Landroidx/media3/common/text/a;->o:F

    .line 73
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 76
    move-result-object v15

    .line 77
    move-object/from16 v16, v1

    .line 79
    iget v1, v0, Landroidx/media3/common/text/a;->p:I

    .line 81
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    move-result-object v1

    .line 85
    move-object/from16 v17, v1

    .line 87
    iget v1, v0, Landroidx/media3/common/text/a;->q:F

    .line 89
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 92
    move-result-object v1

    .line 93
    move-object/from16 v18, v1

    .line 95
    iget v1, v0, Landroidx/media3/common/text/a;->r:I

    .line 97
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    move-result-object v1

    .line 101
    move-object/from16 v19, v18

    .line 103
    move-object/from16 v18, v1

    .line 105
    move-object/from16 v1, v16

    .line 107
    move-object/from16 v16, v17

    .line 109
    move-object/from16 v17, v19

    .line 111
    filled-new-array/range {v1 .. v18}, [Ljava/lang/Object;

    .line 114
    move-result-object v1

    .line 115
    invoke-static {v1}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 118
    move-result v1

    .line 119
    return v1
.end method
