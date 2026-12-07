.class public Landroidx/constraintlayout/motion/widget/s;
.super Ljava/lang/Object;
.source "MotionScene.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/motion/widget/s$b;
    }
.end annotation


# static fields
.field private static final A:I = -0x2

.field public static final B:I = -0x1

.field private static final C:Z = false

.field public static final D:I = 0x0

.field public static final E:I = 0x1

.field public static final F:I = 0x2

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

.field static final Q:I = 0x0

.field static final R:I = 0x1

.field static final S:I = 0x2

.field static final T:I = 0x3

.field static final U:I = 0x4

.field static final V:I = 0x5

.field static final W:I = 0x6

.field private static final u:Ljava/lang/String;

.field private static final v:Z = false

.field private static final w:I = 0x8

.field static final x:I = 0x0

.field static final y:I = 0x1

.field private static final z:I = -0x1


# instance fields
.field private final a:Landroidx/constraintlayout/motion/widget/MotionLayout;

.field b:Landroidx/constraintlayout/widget/j;

.field c:Landroidx/constraintlayout/motion/widget/s$b;

.field private d:Z

.field private e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/s$b;",
            ">;"
        }
    .end annotation
.end field

.field private f:Landroidx/constraintlayout/motion/widget/s$b;

.field private g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/s$b;",
            ">;"
        }
    .end annotation
.end field

.field private h:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/constraintlayout/widget/e;",
            ">;"
        }
    .end annotation
.end field

.field private i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private j:Landroid/util/SparseIntArray;

.field private k:I

.field private l:I

.field private m:Landroid/view/MotionEvent;

.field private n:Z

.field private o:Z

.field private p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

.field private q:Z

.field final r:Landroidx/constraintlayout/motion/widget/z;

.field s:F

.field t:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ViewTransition"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->P:Ljava/lang/String;

    const-string v0, "MotionScene"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->u:Ljava/lang/String;

    const-string v0, "MotionScene"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->G:Ljava/lang/String;

    const-string v0, "Transition"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->H:Ljava/lang/String;

    const-string v0, "OnSwipe"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->I:Ljava/lang/String;

    const-string v0, "OnClick"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->J:Ljava/lang/String;

    const-string v0, "StateSet"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->K:Ljava/lang/String;

    const-string v0, "Include"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->L:Ljava/lang/String;

    const-string v0, "include"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->M:Ljava/lang/String;

    const-string v0, "KeyFrameSet"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->N:Ljava/lang/String;

    const-string v0, "ConstraintSet"

    sput-object v0, Landroidx/constraintlayout/motion/widget/s;->O:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Landroidx/constraintlayout/motion/widget/MotionLayout;I)V
    .locals 3

    .prologue
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->b:Landroidx/constraintlayout/widget/j;

    .line 19
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    const/4 v1, 0x0

    .line 20
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/s;->d:Z

    .line 21
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 22
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->f:Landroidx/constraintlayout/motion/widget/s$b;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->g:Ljava/util/ArrayList;

    .line 24
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 25
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->i:Ljava/util/HashMap;

    .line 26
    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->j:Landroid/util/SparseIntArray;

    const/16 v0, 0x190

    .line 27
    iput v0, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 28
    iput v1, p0, Landroidx/constraintlayout/motion/widget/s;->l:I

    .line 29
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/s;->n:Z

    .line 30
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/s;->o:Z

    .line 31
    iput-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 32
    new-instance v0, Landroidx/constraintlayout/motion/widget/z;

    invoke-direct {v0, p2}, Landroidx/constraintlayout/motion/widget/z;-><init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->r:Landroidx/constraintlayout/motion/widget/z;

    .line 33
    invoke-direct {p0, p1, p3}, Landroidx/constraintlayout/motion/widget/s;->W(Landroid/content/Context;I)V

    .line 34
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    sget p2, Landroidx/constraintlayout/widget/h$b;->u0:I

    new-instance p3, Landroidx/constraintlayout/widget/e;

    invoke-direct {p3}, Landroidx/constraintlayout/widget/e;-><init>()V

    invoke-virtual {p1, p2, p3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 35
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->i:Ljava/util/HashMap;

    sget p2, Landroidx/constraintlayout/widget/h$b;->u0:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const-string p3, "motion_base"

    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->b:Landroidx/constraintlayout/widget/j;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/s;->d:Z

    .line 5
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 6
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->f:Landroidx/constraintlayout/motion/widget/s$b;

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->g:Ljava/util/ArrayList;

    .line 8
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 9
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->i:Ljava/util/HashMap;

    .line 10
    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->j:Landroid/util/SparseIntArray;

    const/16 v0, 0x190

    .line 11
    iput v0, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 12
    iput v1, p0, Landroidx/constraintlayout/motion/widget/s;->l:I

    .line 13
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/s;->n:Z

    .line 14
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/s;->o:Z

    .line 15
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 16
    new-instance v0, Landroidx/constraintlayout/motion/widget/z;

    invoke-direct {v0, p1}, Landroidx/constraintlayout/motion/widget/z;-><init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->r:Landroidx/constraintlayout/motion/widget/z;

    return-void
.end method

.method static A(Landroid/content/Context;ILorg/xmlpull/v1/XmlPullParser;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, ".("

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {p0, p1}, Landroidx/constraintlayout/motion/widget/c;->i(Landroid/content/Context;I)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string p0, ".xml:"

    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 23
    move-result p0

    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    const-string p0, ") \""

    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    const-string p0, "\""

    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method private H(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->b:Landroidx/constraintlayout/widget/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-virtual {v0, p1, v1, v1}, Landroidx/constraintlayout/widget/j;->e(III)I

    .line 9
    move-result v0

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    return p1
.end method

.method private S(I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->j:Landroid/util/SparseIntArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseIntArray;->get(I)I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->j:Landroid/util/SparseIntArray;

    .line 9
    invoke-virtual {v1}, Landroid/util/SparseIntArray;->size()I

    .line 12
    move-result v1

    .line 13
    :goto_0
    if-lez v0, :cond_2

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, p1, :cond_0

    .line 18
    return v2

    .line 19
    :cond_0
    add-int/lit8 v3, v1, -0x1

    .line 21
    if-gez v1, :cond_1

    .line 23
    return v2

    .line 24
    :cond_1
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->j:Landroid/util/SparseIntArray;

    .line 26
    invoke-virtual {v1, v0}, Landroid/util/SparseIntArray;->get(I)I

    .line 29
    move-result v0

    .line 30
    move v1, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const/4 p1, 0x0

    .line 33
    return p1
.end method

.method private U()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private W(Landroid/content/Context;I)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    const/4 v3, 0x1

    .line 15
    if-eq v1, v3, :cond_6

    .line 17
    const/4 v4, 0x2

    .line 18
    if-eq v1, v4, :cond_0

    .line 20
    goto/16 :goto_4

    .line 22
    :cond_0
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 29
    move-result v5

    .line 30
    const/4 v6, -0x1

    .line 31
    sparse-switch v5, :sswitch_data_0

    .line 34
    goto/16 :goto_1

    .line 36
    :sswitch_0
    const-string v3, "include"

    .line 38
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 44
    const/4 v3, 0x6

    .line 45
    goto :goto_2

    .line 46
    :sswitch_1
    const-string v3, "StateSet"

    .line 48
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 54
    const/4 v3, 0x4

    .line 55
    goto :goto_2

    .line 56
    :sswitch_2
    const-string v3, "MotionScene"

    .line 58
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_1

    .line 64
    const/4 v3, 0x0

    .line 65
    goto :goto_2

    .line 66
    :sswitch_3
    const-string v3, "OnSwipe"

    .line 68
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_1

    .line 74
    move v3, v4

    .line 75
    goto :goto_2

    .line 76
    :sswitch_4
    const-string v3, "OnClick"

    .line 78
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_1

    .line 84
    const/4 v3, 0x3

    .line 85
    goto :goto_2

    .line 86
    :sswitch_5
    const-string v4, "Transition"

    .line 88
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_1

    .line 94
    goto :goto_2

    .line 95
    :sswitch_6
    const-string v3, "ViewTransition"

    .line 97
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_1

    .line 103
    const/16 v3, 0x9

    .line 105
    goto :goto_2

    .line 106
    :sswitch_7
    const-string v3, "Include"

    .line 108
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_1

    .line 114
    const/4 v3, 0x7

    .line 115
    goto :goto_2

    .line 116
    :sswitch_8
    const-string v3, "KeyFrameSet"

    .line 118
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_1

    .line 124
    const/16 v3, 0x8

    .line 126
    goto :goto_2

    .line 127
    :sswitch_9
    const-string v3, "ConstraintSet"

    .line 129
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_1

    .line 135
    const/4 v3, 0x5

    .line 136
    goto :goto_2

    .line 137
    :cond_1
    :goto_1
    move v3, v6

    .line 138
    :goto_2
    packed-switch v3, :pswitch_data_0

    .line 141
    goto/16 :goto_4

    .line 143
    :pswitch_0
    new-instance v1, Landroidx/constraintlayout/motion/widget/y;

    .line 145
    invoke-direct {v1, p1, v0}, Landroidx/constraintlayout/motion/widget/y;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 148
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s;->r:Landroidx/constraintlayout/motion/widget/z;

    .line 150
    invoke-virtual {v3, v1}, Landroidx/constraintlayout/motion/widget/z;->b(Landroidx/constraintlayout/motion/widget/y;)V

    .line 153
    goto/16 :goto_4

    .line 155
    :pswitch_1
    new-instance v1, Landroidx/constraintlayout/motion/widget/i;

    .line 157
    invoke-direct {v1, p1, v0}, Landroidx/constraintlayout/motion/widget/i;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 160
    if-eqz v2, :cond_5

    .line 162
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/s$b;->f(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 165
    move-result-object v3

    .line 166
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 169
    goto/16 :goto_4

    .line 171
    :pswitch_2
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/s;->c0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 174
    goto/16 :goto_4

    .line 176
    :pswitch_3
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/s;->a0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)I

    .line 179
    goto/16 :goto_4

    .line 181
    :pswitch_4
    new-instance v1, Landroidx/constraintlayout/widget/j;

    .line 183
    invoke-direct {v1, p1, v0}, Landroidx/constraintlayout/widget/j;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 186
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->b:Landroidx/constraintlayout/widget/j;

    .line 188
    goto :goto_4

    .line 189
    :pswitch_5
    if-eqz v2, :cond_5

    .line 191
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 193
    invoke-virtual {v1}, Landroid/view/View;->isInEditMode()Z

    .line 196
    move-result v1

    .line 197
    if-nez v1, :cond_5

    .line 199
    invoke-virtual {v2, p1, v0}, Landroidx/constraintlayout/motion/widget/s$b;->v(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 202
    goto :goto_4

    .line 203
    :pswitch_6
    if-nez v2, :cond_2

    .line 205
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 208
    move-result-object v1

    .line 209
    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 212
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 215
    :cond_2
    if-eqz v2, :cond_5

    .line 217
    new-instance v1, Landroidx/constraintlayout/motion/widget/u;

    .line 219
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 221
    invoke-direct {v1, p1, v3, v0}, Landroidx/constraintlayout/motion/widget/u;-><init>(Landroid/content/Context;Landroidx/constraintlayout/motion/widget/MotionLayout;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 224
    invoke-static {v2, v1}, Landroidx/constraintlayout/motion/widget/s$b;->n(Landroidx/constraintlayout/motion/widget/s$b;Landroidx/constraintlayout/motion/widget/u;)Landroidx/constraintlayout/motion/widget/u;

    .line 227
    goto :goto_4

    .line 228
    :pswitch_7
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 230
    new-instance v2, Landroidx/constraintlayout/motion/widget/s$b;

    .line 232
    invoke-direct {v2, p0, p1, v0}, Landroidx/constraintlayout/motion/widget/s$b;-><init>(Landroidx/constraintlayout/motion/widget/s;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 235
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 240
    if-nez v1, :cond_3

    .line 242
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/s$b;->e(Landroidx/constraintlayout/motion/widget/s$b;)Z

    .line 245
    move-result v1

    .line 246
    if-nez v1, :cond_3

    .line 248
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 250
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 253
    move-result-object v1

    .line 254
    if-eqz v1, :cond_3

    .line 256
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 258
    invoke-static {v1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 261
    move-result-object v1

    .line 262
    iget-boolean v3, p0, Landroidx/constraintlayout/motion/widget/s;->q:Z

    .line 264
    invoke-virtual {v1, v3}, Landroidx/constraintlayout/motion/widget/u;->D(Z)V

    .line 267
    :cond_3
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/s$b;->e(Landroidx/constraintlayout/motion/widget/s$b;)Z

    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_5

    .line 273
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 276
    move-result v1

    .line 277
    if-ne v1, v6, :cond_4

    .line 279
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/s;->f:Landroidx/constraintlayout/motion/widget/s$b;

    .line 281
    goto :goto_3

    .line 282
    :cond_4
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->g:Ljava/util/ArrayList;

    .line 284
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 287
    :goto_3
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 289
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 292
    goto :goto_4

    .line 293
    :pswitch_8
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/s;->d0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 296
    :cond_5
    :goto_4
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 299
    move-result v1
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 300
    goto/16 :goto_0

    .line 302
    :catch_0
    :cond_6
    return-void

    .line 31
    :sswitch_data_0
    .sparse-switch
        -0x50764adb -> :sswitch_9
        -0x49df9cec -> :sswitch_8
        -0x28fe1378 -> :sswitch_7
        0x3b205fa -> :sswitch_6
        0x100d4975 -> :sswitch_5
        0x12a432c9 -> :sswitch_4
        0x138aac7b -> :sswitch_3
        0x2f487256 -> :sswitch_2
        0x526c4e31 -> :sswitch_1
        0x73c954a8 -> :sswitch_0
    .end sparse-switch

    .line 138
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static synthetic a(Landroidx/constraintlayout/motion/widget/s;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/constraintlayout/motion/widget/s;->l:I

    .line 3
    return p0
.end method

.method private a0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    const/4 v3, 0x4

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    new-instance v7, Landroidx/constraintlayout/widget/e;

    .line 13
    invoke-direct {v7}, Landroidx/constraintlayout/widget/e;-><init>()V

    .line 16
    const/4 v8, 0x0

    .line 17
    invoke-virtual {v7, v8}, Landroidx/constraintlayout/widget/e;->d1(Z)V

    .line 20
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    .line 23
    move-result v9

    .line 24
    move v11, v8

    .line 25
    const/4 v12, -0x1

    .line 26
    const/4 v13, -0x1

    .line 27
    :goto_0
    if-ge v11, v9, :cond_9

    .line 29
    invoke-interface {v2, v11}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    .line 32
    move-result-object v14

    .line 33
    invoke-interface {v2, v11}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    .line 36
    move-result-object v15

    .line 37
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 43
    move-result v16

    .line 44
    sparse-switch v16, :sswitch_data_0

    .line 47
    :goto_1
    const/4 v10, -0x1

    .line 48
    goto :goto_2

    .line 49
    :sswitch_0
    const-string v10, "stateLabels"

    .line 51
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result v10

    .line 55
    if-nez v10, :cond_0

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    move v10, v4

    .line 59
    goto :goto_2

    .line 60
    :sswitch_1
    const-string v10, "id"

    .line 62
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v10

    .line 66
    if-nez v10, :cond_1

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    move v10, v5

    .line 70
    goto :goto_2

    .line 71
    :sswitch_2
    const-string v10, "constraintRotate"

    .line 73
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    move-result v10

    .line 77
    if-nez v10, :cond_2

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move v10, v6

    .line 81
    goto :goto_2

    .line 82
    :sswitch_3
    const-string v10, "deriveConstraintsFrom"

    .line 84
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    move-result v10

    .line 88
    if-nez v10, :cond_3

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    move v10, v8

    .line 92
    :goto_2
    packed-switch v10, :pswitch_data_0

    .line 95
    goto/16 :goto_5

    .line 97
    :pswitch_0
    invoke-virtual {v7, v15}, Landroidx/constraintlayout/widget/e;->u1(Ljava/lang/String;)V

    .line 100
    goto/16 :goto_5

    .line 102
    :pswitch_1
    invoke-direct {v0, v1, v15}, Landroidx/constraintlayout/motion/widget/s;->v(Landroid/content/Context;Ljava/lang/String;)I

    .line 105
    move-result v12

    .line 106
    iget-object v10, v0, Landroidx/constraintlayout/motion/widget/s;->i:Ljava/util/HashMap;

    .line 108
    invoke-static {v15}, Landroidx/constraintlayout/motion/widget/s;->r0(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    move-result-object v14

    .line 112
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    move-result-object v15

    .line 116
    invoke-virtual {v10, v14, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    invoke-static {v1, v12}, Landroidx/constraintlayout/motion/widget/c;->i(Landroid/content/Context;I)Ljava/lang/String;

    .line 122
    move-result-object v10

    .line 123
    iput-object v10, v7, Landroidx/constraintlayout/widget/e;->b:Ljava/lang/String;

    .line 125
    goto/16 :goto_5

    .line 127
    :pswitch_2
    :try_start_0
    invoke-static {v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 130
    move-result v10

    .line 131
    iput v10, v7, Landroidx/constraintlayout/widget/e;->e:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    goto/16 :goto_5

    .line 135
    :catch_0
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    invoke-virtual {v15}, Ljava/lang/String;->hashCode()I

    .line 141
    move-result v10

    .line 142
    sparse-switch v10, :sswitch_data_1

    .line 145
    :goto_3
    const/4 v10, -0x1

    .line 146
    goto :goto_4

    .line 147
    :sswitch_4
    const-string v10, "x_right"

    .line 149
    invoke-virtual {v15, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    move-result v10

    .line 153
    if-nez v10, :cond_4

    .line 155
    goto :goto_3

    .line 156
    :cond_4
    move v10, v3

    .line 157
    goto :goto_4

    .line 158
    :sswitch_5
    const-string v10, "right"

    .line 160
    invoke-virtual {v15, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    move-result v10

    .line 164
    if-nez v10, :cond_5

    .line 166
    goto :goto_3

    .line 167
    :cond_5
    move v10, v4

    .line 168
    goto :goto_4

    .line 169
    :sswitch_6
    const-string v10, "none"

    .line 171
    invoke-virtual {v15, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    move-result v10

    .line 175
    if-nez v10, :cond_6

    .line 177
    goto :goto_3

    .line 178
    :cond_6
    move v10, v5

    .line 179
    goto :goto_4

    .line 180
    :sswitch_7
    const-string v10, "left"

    .line 182
    invoke-virtual {v15, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    move-result v10

    .line 186
    if-nez v10, :cond_7

    .line 188
    goto :goto_3

    .line 189
    :cond_7
    move v10, v6

    .line 190
    goto :goto_4

    .line 191
    :sswitch_8
    const-string v10, "x_left"

    .line 193
    invoke-virtual {v15, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    move-result v10

    .line 197
    if-nez v10, :cond_8

    .line 199
    goto :goto_3

    .line 200
    :cond_8
    move v10, v8

    .line 201
    :goto_4
    packed-switch v10, :pswitch_data_1

    .line 204
    goto :goto_5

    .line 205
    :pswitch_3
    iput v4, v7, Landroidx/constraintlayout/widget/e;->e:I

    .line 207
    goto :goto_5

    .line 208
    :pswitch_4
    iput v6, v7, Landroidx/constraintlayout/widget/e;->e:I

    .line 210
    goto :goto_5

    .line 211
    :pswitch_5
    iput v8, v7, Landroidx/constraintlayout/widget/e;->e:I

    .line 213
    goto :goto_5

    .line 214
    :pswitch_6
    iput v5, v7, Landroidx/constraintlayout/widget/e;->e:I

    .line 216
    goto :goto_5

    .line 217
    :pswitch_7
    iput v3, v7, Landroidx/constraintlayout/widget/e;->e:I

    .line 219
    goto :goto_5

    .line 220
    :pswitch_8
    invoke-direct {v0, v1, v15}, Landroidx/constraintlayout/motion/widget/s;->v(Landroid/content/Context;Ljava/lang/String;)I

    .line 223
    move-result v13

    .line 224
    :goto_5
    add-int/2addr v11, v6

    .line 225
    goto/16 :goto_0

    .line 227
    :cond_9
    const/4 v10, -0x1

    .line 228
    if-eq v12, v10, :cond_c

    .line 230
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 232
    iget v3, v3, Landroidx/constraintlayout/motion/widget/MotionLayout;->K2:I

    .line 234
    if-eqz v3, :cond_a

    .line 236
    invoke-virtual {v7, v6}, Landroidx/constraintlayout/widget/e;->E1(Z)V

    .line 239
    :cond_a
    invoke-virtual {v7, v1, v2}, Landroidx/constraintlayout/widget/e;->z0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 242
    if-eq v13, v10, :cond_b

    .line 244
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/s;->j:Landroid/util/SparseIntArray;

    .line 246
    invoke-virtual {v1, v12, v13}, Landroid/util/SparseIntArray;->put(II)V

    .line 249
    :cond_b
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 251
    invoke-virtual {v1, v12, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 254
    :cond_c
    return v12

    .line 44
    :sswitch_data_0
    .sparse-switch
        -0x59328327 -> :sswitch_3
        -0x44bbba68 -> :sswitch_2
        0xd1b -> :sswitch_1
        0x3a049ff0 -> :sswitch_0
    .end sparse-switch

    .line 92
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 142
    :sswitch_data_1
    .sparse-switch
        -0x2dcd1c92 -> :sswitch_8
        0x32a007 -> :sswitch_7
        0x33af38 -> :sswitch_6
        0x677c21c -> :sswitch_5
        0x747feb95 -> :sswitch_4
    .end sparse-switch

    .line 201
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch
.end method

.method static synthetic b(Landroidx/constraintlayout/motion/widget/s;)Landroid/util/SparseArray;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 3
    return-object p0
.end method

.method private b0(Landroid/content/Context;I)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 8
    move-result-object p2

    .line 9
    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 12
    move-result v0

    .line 13
    :goto_0
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 16
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x2

    .line 21
    if-ne v2, v0, :cond_0

    .line 23
    const-string v0, "ConstraintSet"

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/motion/widget/s;->a0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)I

    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 39
    move-result v0
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    goto :goto_0

    .line 41
    :catch_0
    :cond_1
    const/4 p1, -0x1

    .line 42
    return p1
.end method

.method static synthetic c(Landroidx/constraintlayout/motion/widget/s;Landroid/content/Context;I)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/motion/widget/s;->b0(Landroid/content/Context;I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private c0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Landroidx/constraintlayout/widget/h$c;->Mf:[I

    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_1

    .line 18
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 21
    move-result v2

    .line 22
    sget v3, Landroidx/constraintlayout/widget/h$c;->Nf:I

    .line 24
    if-ne v2, v3, :cond_0

    .line 26
    const/4 v3, -0x1

    .line 27
    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 30
    move-result v2

    .line 31
    invoke-direct {p0, p1, v2}, Landroidx/constraintlayout/motion/widget/s;->b0(Landroid/content/Context;I)I

    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 40
    return-void
.end method

.method static synthetic d(Landroidx/constraintlayout/motion/widget/s;)Landroidx/constraintlayout/motion/widget/MotionLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    return-object p0
.end method

.method private d0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Landroidx/constraintlayout/widget/h$c;->Nd:[I

    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 14
    move-result p2

    .line 15
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    if-ge v1, p2, :cond_2

    .line 19
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 22
    move-result v2

    .line 23
    sget v3, Landroidx/constraintlayout/widget/h$c;->Od:I

    .line 25
    if-ne v2, v3, :cond_0

    .line 27
    iget v3, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 29
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 32
    move-result v2

    .line 33
    iput v2, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 35
    const/16 v3, 0x8

    .line 37
    if-ge v2, v3, :cond_1

    .line 39
    iput v3, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    sget v3, Landroidx/constraintlayout/widget/h$c;->Pd:I

    .line 44
    if-ne v2, v3, :cond_1

    .line 46
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 49
    move-result v2

    .line 50
    iput v2, p0, Landroidx/constraintlayout/motion/widget/s;->l:I

    .line 52
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 58
    return-void
.end method

.method static synthetic e(Landroidx/constraintlayout/motion/widget/s;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 3
    return p0
.end method

.method private h0(ILandroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/constraintlayout/widget/e;

    .line 9
    iget-object v1, v0, Landroidx/constraintlayout/widget/e;->b:Ljava/lang/String;

    .line 11
    iput-object v1, v0, Landroidx/constraintlayout/widget/e;->c:Ljava/lang/String;

    .line 13
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->j:Landroid/util/SparseIntArray;

    .line 15
    invoke-virtual {v1, p1}, Landroid/util/SparseIntArray;->get(I)I

    .line 18
    move-result p1

    .line 19
    if-lez p1, :cond_1

    .line 21
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/motion/widget/s;->h0(ILandroidx/constraintlayout/motion/widget/MotionLayout;)V

    .line 24
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 26
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroidx/constraintlayout/widget/e;

    .line 32
    if-nez p2, :cond_0

    .line 34
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 36
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    move-result-object p2

    .line 40
    invoke-static {p2, p1}, Landroidx/constraintlayout/motion/widget/c;->i(Landroid/content/Context;I)Ljava/lang/String;

    .line 43
    return-void

    .line 44
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 46
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    iget-object v1, v0, Landroidx/constraintlayout/widget/e;->c:Ljava/lang/String;

    .line 51
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    const-string v1, "/"

    .line 56
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    iget-object v1, p2, Landroidx/constraintlayout/widget/e;->c:Ljava/lang/String;

    .line 61
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    move-result-object p1

    .line 68
    iput-object p1, v0, Landroidx/constraintlayout/widget/e;->c:Ljava/lang/String;

    .line 70
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/widget/e;->M0(Landroidx/constraintlayout/widget/e;)V

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 76
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    iget-object v1, v0, Landroidx/constraintlayout/widget/e;->c:Ljava/lang/String;

    .line 81
    const-string v2, "  layout"

    .line 83
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    move-result-object p1

    .line 87
    iput-object p1, v0, Landroidx/constraintlayout/widget/e;->c:Ljava/lang/String;

    .line 89
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/widget/e;->L0(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 92
    :goto_0
    invoke-virtual {v0, v0}, Landroidx/constraintlayout/widget/e;->q(Landroidx/constraintlayout/widget/e;)V

    .line 95
    return-void
.end method

.method public static r0(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-string p0, ""

    .line 5
    return-object p0

    .line 6
    :cond_0
    const/16 v0, 0x2f

    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 11
    move-result v0

    .line 12
    if-gez v0, :cond_1

    .line 14
    return-object p0

    .line 15
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private v(Landroid/content/Context;Ljava/lang/String;)I
    .locals 5

    .prologue
    .line 1
    const-string v0, "/"

    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, -0x1

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/16 v0, 0x2f

    .line 13
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    .line 16
    move-result v0

    .line 17
    add-int/2addr v0, v1

    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    move-result-object v3

    .line 26
    const-string v4, "id"

    .line 28
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v3, v0, v4, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    move-result p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move p1, v2

    .line 38
    :goto_0
    if-ne p1, v2, :cond_1

    .line 40
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 43
    move-result v0

    .line 44
    if-le v0, v1, :cond_1

    .line 46
    invoke-virtual {p2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 53
    move-result p1

    .line 54
    :cond_1
    return p1
.end method

.method private w(Landroidx/constraintlayout/motion/widget/s$b;)I
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->o(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_2

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 17
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 19
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Landroidx/constraintlayout/motion/widget/s$b;

    .line 25
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/s$b;->o(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 28
    move-result v2

    .line 29
    if-ne v2, p1, :cond_0

    .line 31
    return v1

    .line 32
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v0

    .line 36
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    const-string v0, "The transition must have an id"

    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p1
.end method


# virtual methods
.method public varargs B([Ljava/lang/String;)[I
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 6
    move-result v0

    .line 7
    new-array v1, v0, [I

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    if-ge v2, v0, :cond_1

    .line 13
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 15
    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Landroidx/constraintlayout/widget/e;

    .line 21
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 23
    invoke-virtual {v5, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 26
    move-result v5

    .line 27
    invoke-virtual {v4, p1}, Landroidx/constraintlayout/widget/e;->B0([Ljava/lang/String;)Z

    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_0

    .line 33
    invoke-virtual {v4}, Landroidx/constraintlayout/widget/e;->s0()[Ljava/lang/String;

    .line 36
    add-int/lit8 v4, v3, 0x1

    .line 38
    aput v5, v1, v3

    .line 40
    move v3, v4

    .line 41
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([II)[I

    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method C()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->i()F

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method D()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->j()F

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method E()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->k()Z

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public F(Landroid/view/View;I)F
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method G(FF)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/motion/widget/u;->l(FF)F

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method I()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->m()I

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method J()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->n()F

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method K()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->o()F

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method L()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->p()F

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method M()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->q()F

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public N()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->m(Landroidx/constraintlayout/motion/widget/s$b;)F

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method O()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public P(I)Landroidx/constraintlayout/motion/widget/s$b;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    if-ge v2, v1, :cond_1

    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    check-cast v3, Landroidx/constraintlayout/motion/widget/s$b;

    .line 18
    invoke-static {v3}, Landroidx/constraintlayout/motion/widget/s$b;->o(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 21
    move-result v4

    .line 22
    if-ne v4, p1, :cond_0

    .line 24
    return-object v3

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method Q(I)I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :cond_0
    if-ge v3, v1, :cond_1

    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    check-cast v4, Landroidx/constraintlayout/motion/widget/s$b;

    .line 19
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 22
    move-result v4

    .line 23
    if-ne v4, p1, :cond_0

    .line 25
    return v2

    .line 26
    :cond_1
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method public R(I)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroidx/constraintlayout/motion/widget/s$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/s;->H(I)I

    .line 4
    move-result p1

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_2

    .line 19
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v4

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 25
    check-cast v4, Landroidx/constraintlayout/motion/widget/s$b;

    .line 27
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 30
    move-result v5

    .line 31
    if-eq v5, p1, :cond_1

    .line 33
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 36
    move-result v5

    .line 37
    if-ne v5, p1, :cond_0

    .line 39
    :cond_1
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    return-object v0
.end method

.method T(Landroid/view/View;I)Z
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->f(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v2

    .line 15
    move v3, v1

    .line 16
    :cond_1
    if-ge v3, v2, :cond_3

    .line 18
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v4

    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 24
    check-cast v4, Landroidx/constraintlayout/motion/widget/i;

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 29
    move-result v5

    .line 30
    invoke-virtual {v4, v5}, Landroidx/constraintlayout/motion/widget/i;->d(I)Ljava/util/ArrayList;

    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 37
    move-result v5

    .line 38
    move v6, v1

    .line 39
    :cond_2
    if-ge v6, v5, :cond_1

    .line 41
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v7

    .line 45
    add-int/lit8 v6, v6, 0x1

    .line 47
    check-cast v7, Landroidx/constraintlayout/motion/widget/f;

    .line 49
    iget v7, v7, Landroidx/constraintlayout/motion/widget/f;->a:I

    .line 51
    if-ne v7, p2, :cond_2

    .line 53
    const/4 p1, 0x1

    .line 54
    return p1

    .line 55
    :cond_3
    return v1
.end method

.method public V(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->r:Landroidx/constraintlayout/motion/widget/z;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/motion/widget/z;->h(I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public X(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 9
    if-nez p1, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public Y(I)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/Integer;

    .line 29
    if-nez v2, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 35
    move-result v2

    .line 36
    if-ne v2, p1, :cond_0

    .line 38
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Ljava/lang/String;

    .line 44
    return-object p1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return-object p1
.end method

.method protected Z(ZIIII)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method e0(FF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/motion/widget/u;->w(FF)V

    .line 20
    :cond_0
    return-void
.end method

.method public f(Landroidx/constraintlayout/motion/widget/MotionLayout;I)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :cond_0
    if-ge v3, v1, :cond_1

    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    check-cast v4, Landroidx/constraintlayout/motion/widget/s$b;

    .line 19
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v5

    .line 27
    if-lez v5, :cond_0

    .line 29
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 36
    move-result v5

    .line 37
    move v6, v2

    .line 38
    :goto_0
    if-ge v6, v5, :cond_0

    .line 40
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    move-result-object v7

    .line 44
    add-int/lit8 v6, v6, 0x1

    .line 46
    check-cast v7, Landroidx/constraintlayout/motion/widget/s$b$a;

    .line 48
    invoke-virtual {v7, p1}, Landroidx/constraintlayout/motion/widget/s$b$a;->c(Landroidx/constraintlayout/motion/widget/MotionLayout;)V

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->g:Ljava/util/ArrayList;

    .line 54
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 57
    move-result v1

    .line 58
    move v3, v2

    .line 59
    :cond_2
    if-ge v3, v1, :cond_3

    .line 61
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v4

    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 67
    check-cast v4, Landroidx/constraintlayout/motion/widget/s$b;

    .line 69
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 76
    move-result v5

    .line 77
    if-lez v5, :cond_2

    .line 79
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 86
    move-result v5

    .line 87
    move v6, v2

    .line 88
    :goto_1
    if-ge v6, v5, :cond_2

    .line 90
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v7

    .line 94
    add-int/lit8 v6, v6, 0x1

    .line 96
    check-cast v7, Landroidx/constraintlayout/motion/widget/s$b$a;

    .line 98
    invoke-virtual {v7, p1}, Landroidx/constraintlayout/motion/widget/s$b$a;->c(Landroidx/constraintlayout/motion/widget/MotionLayout;)V

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 104
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 107
    move-result v1

    .line 108
    move v3, v2

    .line 109
    :cond_4
    if-ge v3, v1, :cond_5

    .line 111
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 114
    move-result-object v4

    .line 115
    add-int/lit8 v3, v3, 0x1

    .line 117
    check-cast v4, Landroidx/constraintlayout/motion/widget/s$b;

    .line 119
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 122
    move-result-object v5

    .line 123
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 126
    move-result v5

    .line 127
    if-lez v5, :cond_4

    .line 129
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 136
    move-result v6

    .line 137
    move v7, v2

    .line 138
    :goto_2
    if-ge v7, v6, :cond_4

    .line 140
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 143
    move-result-object v8

    .line 144
    add-int/lit8 v7, v7, 0x1

    .line 146
    check-cast v8, Landroidx/constraintlayout/motion/widget/s$b$a;

    .line 148
    invoke-virtual {v8, p1, p2, v4}, Landroidx/constraintlayout/motion/widget/s$b$a;->a(Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/motion/widget/s$b;)V

    .line 151
    goto :goto_2

    .line 152
    :cond_5
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->g:Ljava/util/ArrayList;

    .line 154
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 157
    move-result v1

    .line 158
    move v3, v2

    .line 159
    :cond_6
    if-ge v3, v1, :cond_7

    .line 161
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 164
    move-result-object v4

    .line 165
    add-int/lit8 v3, v3, 0x1

    .line 167
    check-cast v4, Landroidx/constraintlayout/motion/widget/s$b;

    .line 169
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 172
    move-result-object v5

    .line 173
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 176
    move-result v5

    .line 177
    if-lez v5, :cond_6

    .line 179
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->p(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 182
    move-result-object v5

    .line 183
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 186
    move-result v6

    .line 187
    move v7, v2

    .line 188
    :goto_3
    if-ge v7, v6, :cond_6

    .line 190
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 193
    move-result-object v8

    .line 194
    add-int/lit8 v7, v7, 0x1

    .line 196
    check-cast v8, Landroidx/constraintlayout/motion/widget/s$b$a;

    .line 198
    invoke-virtual {v8, p1, p2, v4}, Landroidx/constraintlayout/motion/widget/s$b$a;->a(Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/motion/widget/s$b;)V

    .line 201
    goto :goto_3

    .line 202
    :cond_7
    return-void
.end method

.method f0(FF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/motion/widget/u;->x(FF)V

    .line 20
    :cond_0
    return-void
.end method

.method public g(Landroidx/constraintlayout/motion/widget/s$b;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/s;->w(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v1, v0, p1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 19
    return-void
.end method

.method g0(Landroid/view/MotionEvent;ILandroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 8
    if-nez v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 12
    invoke-virtual {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->v1()Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 15
    move-result-object v1

    .line 16
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 18
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 20
    invoke-interface {v1, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->c(Landroid/view/MotionEvent;)V

    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v2, -0x1

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eq p2, v2, :cond_9

    .line 28
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x0

    .line 33
    if-eqz v4, :cond_6

    .line 35
    const/4 v6, 0x2

    .line 36
    if-eq v4, v6, :cond_1

    .line 38
    goto/16 :goto_1

    .line 40
    :cond_1
    iget-boolean v4, p0, Landroidx/constraintlayout/motion/widget/s;->n:Z

    .line 42
    if-eqz v4, :cond_2

    .line 44
    goto/16 :goto_1

    .line 46
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 49
    move-result v4

    .line 50
    iget v6, p0, Landroidx/constraintlayout/motion/widget/s;->t:F

    .line 52
    sub-float/2addr v4, v6

    .line 53
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 56
    move-result v6

    .line 57
    iget v7, p0, Landroidx/constraintlayout/motion/widget/s;->s:F

    .line 59
    sub-float/2addr v6, v7

    .line 60
    float-to-double v7, v6

    .line 61
    const-wide/16 v9, 0x0

    .line 63
    cmpl-double v7, v7, v9

    .line 65
    if-nez v7, :cond_3

    .line 67
    float-to-double v7, v4

    .line 68
    cmpl-double v7, v7, v9

    .line 70
    if-eqz v7, :cond_c

    .line 72
    :cond_3
    iget-object v7, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 74
    if-nez v7, :cond_4

    .line 76
    goto/16 :goto_2

    .line 78
    :cond_4
    invoke-virtual {p0, p2, v6, v4, v7}, Landroidx/constraintlayout/motion/widget/s;->j(IFFLandroid/view/MotionEvent;)Landroidx/constraintlayout/motion/widget/s$b;

    .line 81
    move-result-object v4

    .line 82
    if-eqz v4, :cond_9

    .line 84
    invoke-virtual {p3, v4}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 87
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 89
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 92
    move-result-object v4

    .line 93
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 95
    invoke-virtual {v4, v6, v0}, Landroidx/constraintlayout/motion/widget/u;->r(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_5

    .line 101
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 103
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getX()F

    .line 106
    move-result v4

    .line 107
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 109
    invoke-virtual {v6}, Landroid/view/MotionEvent;->getY()F

    .line 112
    move-result v6

    .line 113
    invoke-virtual {v0, v4, v6}, Landroid/graphics/RectF;->contains(FF)Z

    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_5

    .line 119
    move v5, v3

    .line 120
    :cond_5
    iput-boolean v5, p0, Landroidx/constraintlayout/motion/widget/s;->o:Z

    .line 122
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 124
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 127
    move-result-object v0

    .line 128
    iget v4, p0, Landroidx/constraintlayout/motion/widget/s;->s:F

    .line 130
    iget v5, p0, Landroidx/constraintlayout/motion/widget/s;->t:F

    .line 132
    invoke-virtual {v0, v4, v5}, Landroidx/constraintlayout/motion/widget/u;->G(FF)V

    .line 135
    goto :goto_1

    .line 136
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 139
    move-result p2

    .line 140
    iput p2, p0, Landroidx/constraintlayout/motion/widget/s;->s:F

    .line 142
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 145
    move-result p2

    .line 146
    iput p2, p0, Landroidx/constraintlayout/motion/widget/s;->t:F

    .line 148
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 150
    iput-boolean v5, p0, Landroidx/constraintlayout/motion/widget/s;->n:Z

    .line 152
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 154
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 157
    move-result-object p1

    .line 158
    if-eqz p1, :cond_c

    .line 160
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 162
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 165
    move-result-object p1

    .line 166
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 168
    invoke-virtual {p1, p2, v0}, Landroidx/constraintlayout/motion/widget/u;->g(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 171
    move-result-object p1

    .line 172
    if-eqz p1, :cond_7

    .line 174
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 176
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 179
    move-result p2

    .line 180
    iget-object p3, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 182
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getY()F

    .line 185
    move-result p3

    .line 186
    invoke-virtual {p1, p2, p3}, Landroid/graphics/RectF;->contains(FF)Z

    .line 189
    move-result p1

    .line 190
    if-nez p1, :cond_7

    .line 192
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 194
    iput-boolean v3, p0, Landroidx/constraintlayout/motion/widget/s;->n:Z

    .line 196
    return-void

    .line 197
    :cond_7
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 199
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 202
    move-result-object p1

    .line 203
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 205
    invoke-virtual {p1, p2, v0}, Landroidx/constraintlayout/motion/widget/u;->r(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 208
    move-result-object p1

    .line 209
    if-eqz p1, :cond_8

    .line 211
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 213
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 216
    move-result p2

    .line 217
    iget-object p3, p0, Landroidx/constraintlayout/motion/widget/s;->m:Landroid/view/MotionEvent;

    .line 219
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getY()F

    .line 222
    move-result p3

    .line 223
    invoke-virtual {p1, p2, p3}, Landroid/graphics/RectF;->contains(FF)Z

    .line 226
    move-result p1

    .line 227
    if-nez p1, :cond_8

    .line 229
    iput-boolean v3, p0, Landroidx/constraintlayout/motion/widget/s;->o:Z

    .line 231
    goto :goto_0

    .line 232
    :cond_8
    iput-boolean v5, p0, Landroidx/constraintlayout/motion/widget/s;->o:Z

    .line 234
    :goto_0
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 236
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 239
    move-result-object p1

    .line 240
    iget p2, p0, Landroidx/constraintlayout/motion/widget/s;->s:F

    .line 242
    iget p3, p0, Landroidx/constraintlayout/motion/widget/s;->t:F

    .line 244
    invoke-virtual {p1, p2, p3}, Landroidx/constraintlayout/motion/widget/u;->A(FF)V

    .line 247
    return-void

    .line 248
    :cond_9
    :goto_1
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/s;->n:Z

    .line 250
    if-eqz v0, :cond_a

    .line 252
    goto :goto_2

    .line 253
    :cond_a
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 255
    if-eqz v0, :cond_b

    .line 257
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 260
    move-result-object v0

    .line 261
    if-eqz v0, :cond_b

    .line 263
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/s;->o:Z

    .line 265
    if-nez v0, :cond_b

    .line 267
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 269
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 272
    move-result-object v0

    .line 273
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/s;->p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 275
    invoke-virtual {v0, p1, v4, p2, p0}, Landroidx/constraintlayout/motion/widget/u;->u(Landroid/view/MotionEvent;Landroidx/constraintlayout/motion/widget/MotionLayout$h;ILandroidx/constraintlayout/motion/widget/s;)V

    .line 278
    :cond_b
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 281
    move-result p2

    .line 282
    iput p2, p0, Landroidx/constraintlayout/motion/widget/s;->s:F

    .line 284
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 287
    move-result p2

    .line 288
    iput p2, p0, Landroidx/constraintlayout/motion/widget/s;->t:F

    .line 290
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 293
    move-result p1

    .line 294
    if-ne p1, v3, :cond_c

    .line 296
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 298
    if-eqz p1, :cond_c

    .line 300
    invoke-interface {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->a()V

    .line 303
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->p:Landroidx/constraintlayout/motion/widget/MotionLayout$h;

    .line 305
    iget p1, p3, Landroidx/constraintlayout/motion/widget/MotionLayout;->p0:I

    .line 307
    if-eq p1, v2, :cond_c

    .line 309
    invoke-virtual {p0, p3, p1}, Landroidx/constraintlayout/motion/widget/s;->i(Landroidx/constraintlayout/motion/widget/MotionLayout;I)Z

    .line 312
    :cond_c
    :goto_2
    return-void
.end method

.method public h(ILandroidx/constraintlayout/motion/widget/o;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->r:Landroidx/constraintlayout/motion/widget/z;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/motion/widget/z;->e(ILandroidx/constraintlayout/motion/widget/o;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method i(Landroidx/constraintlayout/motion/widget/MotionLayout;I)Z
    .locals 9

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/motion/widget/s;->U()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    goto/16 :goto_1

    .line 10
    :cond_0
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/s;->d:Z

    .line 12
    if-eqz v0, :cond_1

    .line 14
    goto/16 :goto_1

    .line 16
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v2

    .line 22
    move v3, v1

    .line 23
    :cond_2
    :goto_0
    if-ge v3, v2, :cond_a

    .line 25
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v4

    .line 29
    add-int/lit8 v3, v3, 0x1

    .line 31
    check-cast v4, Landroidx/constraintlayout/motion/widget/s$b;

    .line 33
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->r(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_3

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 42
    const/4 v6, 0x2

    .line 43
    if-ne v5, v4, :cond_4

    .line 45
    invoke-virtual {v5, v6}, Landroidx/constraintlayout/motion/widget/s$b;->L(I)Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_4

    .line 51
    goto :goto_0

    .line 52
    :cond_4
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 55
    move-result v5

    .line 56
    const/4 v7, 0x1

    .line 57
    if-ne p2, v5, :cond_7

    .line 59
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->r(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 62
    move-result v5

    .line 63
    const/4 v8, 0x4

    .line 64
    if-eq v5, v8, :cond_5

    .line 66
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->r(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 69
    move-result v5

    .line 70
    if-ne v5, v6, :cond_7

    .line 72
    :cond_5
    sget-object p2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->FINISHED:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 74
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 77
    invoke-virtual {p1, v4}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 80
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->r(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 83
    move-result v0

    .line 84
    if-ne v0, v8, :cond_6

    .line 86
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Y1()V

    .line 89
    sget-object p2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->SETUP:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 91
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 94
    sget-object p2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->MOVING:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 96
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 99
    return v7

    .line 100
    :cond_6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 102
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 105
    invoke-virtual {p1, v7}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N0(Z)V

    .line 108
    sget-object v0, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->SETUP:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 110
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 113
    sget-object v0, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->MOVING:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 115
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 118
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 121
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->w1()V

    .line 124
    return v7

    .line 125
    :cond_7
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 128
    move-result v5

    .line 129
    if-ne p2, v5, :cond_2

    .line 131
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->r(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 134
    move-result v5

    .line 135
    const/4 v6, 0x3

    .line 136
    if-eq v5, v6, :cond_8

    .line 138
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->r(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 141
    move-result v5

    .line 142
    if-ne v5, v7, :cond_2

    .line 144
    :cond_8
    sget-object p2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->FINISHED:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 146
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 149
    invoke-virtual {p1, v4}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 152
    invoke-static {v4}, Landroidx/constraintlayout/motion/widget/s$b;->r(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 155
    move-result v0

    .line 156
    if-ne v0, v6, :cond_9

    .line 158
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->a2()V

    .line 161
    sget-object p2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->SETUP:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 163
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 166
    sget-object p2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->MOVING:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 168
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 171
    return v7

    .line 172
    :cond_9
    const/4 v0, 0x0

    .line 173
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 176
    invoke-virtual {p1, v7}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N0(Z)V

    .line 179
    sget-object v0, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->SETUP:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 181
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 184
    sget-object v0, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->MOVING:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 186
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 189
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 192
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->w1()V

    .line 195
    return v7

    .line 196
    :cond_a
    :goto_1
    return v1
.end method

.method i0(Landroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 15
    move-result v1

    .line 16
    invoke-direct {p0, v1}, Landroidx/constraintlayout/motion/widget/s;->S(I)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 22
    return-void

    .line 23
    :cond_0
    invoke-direct {p0, v1, p1}, Landroidx/constraintlayout/motion/widget/s;->h0(ILandroidx/constraintlayout/motion/widget/MotionLayout;)V

    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public j(IFFLandroid/view/MotionEvent;)Landroidx/constraintlayout/motion/widget/s$b;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    const/4 v4, -0x1

    .line 10
    if-eq v1, v4, :cond_7

    .line 12
    invoke-virtual/range {p0 .. p1}, Landroidx/constraintlayout/motion/widget/s;->R(I)Ljava/util/List;

    .line 15
    move-result-object v4

    .line 16
    new-instance v5, Landroid/graphics/RectF;

    .line 18
    invoke-direct {v5}, Landroid/graphics/RectF;-><init>()V

    .line 21
    check-cast v4, Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v6

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v9, 0x0

    .line 30
    :goto_0
    if-ge v7, v6, :cond_6

    .line 32
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v10

    .line 36
    add-int/lit8 v7, v7, 0x1

    .line 38
    check-cast v10, Landroidx/constraintlayout/motion/widget/s$b;

    .line 40
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->q(Landroidx/constraintlayout/motion/widget/s$b;)Z

    .line 43
    move-result v11

    .line 44
    if-eqz v11, :cond_0

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 50
    move-result-object v11

    .line 51
    if-eqz v11, :cond_5

    .line 53
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 56
    move-result-object v11

    .line 57
    iget-boolean v12, v0, Landroidx/constraintlayout/motion/widget/s;->q:Z

    .line 59
    invoke-virtual {v11, v12}, Landroidx/constraintlayout/motion/widget/u;->D(Z)V

    .line 62
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 65
    move-result-object v11

    .line 66
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 68
    invoke-virtual {v11, v12, v5}, Landroidx/constraintlayout/motion/widget/u;->r(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 71
    move-result-object v11

    .line 72
    if-eqz v11, :cond_1

    .line 74
    if-eqz p4, :cond_1

    .line 76
    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getX()F

    .line 79
    move-result v12

    .line 80
    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getY()F

    .line 83
    move-result v13

    .line 84
    invoke-virtual {v11, v12, v13}, Landroid/graphics/RectF;->contains(FF)Z

    .line 87
    move-result v11

    .line 88
    if-nez v11, :cond_1

    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 94
    move-result-object v11

    .line 95
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 97
    invoke-virtual {v11, v12, v5}, Landroidx/constraintlayout/motion/widget/u;->g(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 100
    move-result-object v11

    .line 101
    if-eqz v11, :cond_2

    .line 103
    if-eqz p4, :cond_2

    .line 105
    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getX()F

    .line 108
    move-result v12

    .line 109
    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getY()F

    .line 112
    move-result v13

    .line 113
    invoke-virtual {v11, v12, v13}, Landroid/graphics/RectF;->contains(FF)Z

    .line 116
    move-result v11

    .line 117
    if-nez v11, :cond_2

    .line 119
    goto :goto_0

    .line 120
    :cond_2
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 123
    move-result-object v11

    .line 124
    invoke-virtual {v11, v2, v3}, Landroidx/constraintlayout/motion/widget/u;->a(FF)F

    .line 127
    move-result v11

    .line 128
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 131
    move-result-object v12

    .line 132
    iget-boolean v12, v12, Landroidx/constraintlayout/motion/widget/u;->l:Z

    .line 134
    if-eqz v12, :cond_3

    .line 136
    if-eqz p4, :cond_3

    .line 138
    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getX()F

    .line 141
    move-result v11

    .line 142
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 145
    move-result-object v12

    .line 146
    iget v12, v12, Landroidx/constraintlayout/motion/widget/u;->i:F

    .line 148
    sub-float/2addr v11, v12

    .line 149
    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getY()F

    .line 152
    move-result v12

    .line 153
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 156
    move-result-object v13

    .line 157
    iget v13, v13, Landroidx/constraintlayout/motion/widget/u;->j:F

    .line 159
    sub-float/2addr v12, v13

    .line 160
    add-float v13, v2, v11

    .line 162
    add-float v14, v3, v12

    .line 164
    float-to-double v14, v14

    .line 165
    float-to-double v2, v13

    .line 166
    invoke-static {v14, v15, v2, v3}, Ljava/lang/Math;->atan2(DD)D

    .line 169
    move-result-wide v2

    .line 170
    float-to-double v13, v11

    .line 171
    float-to-double v11, v12

    .line 172
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->atan2(DD)D

    .line 175
    move-result-wide v11

    .line 176
    sub-double/2addr v2, v11

    .line 177
    double-to-float v2, v2

    .line 178
    const/high16 v3, 0x41200000    # 10.0f

    .line 180
    mul-float v11, v2, v3

    .line 182
    :cond_3
    invoke-static {v10}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 185
    move-result v2

    .line 186
    if-ne v2, v1, :cond_4

    .line 188
    const/high16 v2, -0x40800000    # -1.0f

    .line 190
    :goto_1
    mul-float/2addr v11, v2

    .line 191
    goto :goto_2

    .line 192
    :cond_4
    const v2, 0x3f8ccccd    # 1.1f

    .line 195
    goto :goto_1

    .line 196
    :goto_2
    cmpl-float v2, v11, v8

    .line 198
    if-lez v2, :cond_5

    .line 200
    move-object v9, v10

    .line 201
    move v8, v11

    .line 202
    :cond_5
    move/from16 v2, p2

    .line 204
    move/from16 v3, p3

    .line 206
    goto/16 :goto_0

    .line 208
    :cond_6
    return-object v9

    .line 209
    :cond_7
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 211
    return-object v1
.end method

.method public j0(Landroidx/constraintlayout/motion/widget/s$b;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/s;->w(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 13
    :cond_0
    return-void
.end method

.method public k(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/motion/widget/s;->d:Z

    .line 3
    return-void
.end method

.method public k0(ILandroidx/constraintlayout/widget/e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 6
    return-void
.end method

.method public l(IZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->r:Landroidx/constraintlayout/motion/widget/z;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/motion/widget/z;->f(IZ)V

    .line 6
    return-void
.end method

.method public l0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/motion/widget/s$b;->O(I)V

    .line 8
    return-void

    .line 9
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 11
    return-void
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->k(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    return v0
.end method

.method public m0(Landroid/view/View;ILjava/lang/String;Ljava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-nez p3, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-static {p3}, Landroidx/constraintlayout/motion/widget/s$b;->f(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 9
    move-result-object p3

    .line 10
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    move v2, v1

    .line 16
    :cond_1
    if-ge v2, v0, :cond_3

    .line 18
    invoke-virtual {p3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    check-cast v3, Landroidx/constraintlayout/motion/widget/i;

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 29
    move-result v4

    .line 30
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/motion/widget/i;->d(I)Ljava/util/ArrayList;

    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 37
    move-result v4

    .line 38
    move v5, v1

    .line 39
    :cond_2
    :goto_0
    if-ge v5, v4, :cond_1

    .line 41
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v6

    .line 45
    add-int/lit8 v5, v5, 0x1

    .line 47
    check-cast v6, Landroidx/constraintlayout/motion/widget/f;

    .line 49
    iget v6, v6, Landroidx/constraintlayout/motion/widget/f;->a:I

    .line 51
    if-ne v6, p2, :cond_2

    .line 53
    if-eqz p4, :cond_2

    .line 55
    move-object v6, p4

    .line 56
    check-cast v6, Ljava/lang/Float;

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    :goto_1
    return-void
.end method

.method n()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->e()I

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public n0(Z)V
    .locals 1

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/motion/widget/s;->q:Z

    .line 3
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 15
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 18
    move-result-object p1

    .line 19
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/s;->q:Z

    .line 21
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/u;->D(Z)V

    .line 24
    :cond_0
    return-void
.end method

.method o(I)Landroidx/constraintlayout/widget/e;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Landroidx/constraintlayout/motion/widget/s;->p(III)Landroidx/constraintlayout/widget/e;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method o0(II)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->b:Landroidx/constraintlayout/widget/j;

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_2

    .line 6
    invoke-virtual {v0, p1, v1, v1}, Landroidx/constraintlayout/widget/j;->e(III)I

    .line 9
    move-result v0

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, p1

    .line 14
    :goto_0
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/s;->b:Landroidx/constraintlayout/widget/j;

    .line 16
    invoke-virtual {v2, p2, v1, v1}, Landroidx/constraintlayout/widget/j;->e(III)I

    .line 19
    move-result v2

    .line 20
    if-eq v2, v1, :cond_1

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    move v2, p2

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move v0, p1

    .line 26
    goto :goto_1

    .line 27
    :goto_2
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 29
    if-eqz v3, :cond_3

    .line 31
    invoke-static {v3}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 34
    move-result v3

    .line 35
    if-ne v3, p2, :cond_3

    .line 37
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 39
    invoke-static {v3}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 42
    move-result v3

    .line 43
    if-ne v3, p1, :cond_3

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 48
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 51
    move-result v4

    .line 52
    const/4 v5, 0x0

    .line 53
    move v6, v5

    .line 54
    :cond_4
    if-ge v6, v4, :cond_8

    .line 56
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    move-result-object v7

    .line 60
    add-int/lit8 v6, v6, 0x1

    .line 62
    check-cast v7, Landroidx/constraintlayout/motion/widget/s$b;

    .line 64
    invoke-static {v7}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 67
    move-result v8

    .line 68
    if-ne v8, v2, :cond_5

    .line 70
    invoke-static {v7}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 73
    move-result v8

    .line 74
    if-eq v8, v0, :cond_6

    .line 76
    :cond_5
    invoke-static {v7}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 79
    move-result v8

    .line 80
    if-ne v8, p2, :cond_4

    .line 82
    invoke-static {v7}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 85
    move-result v8

    .line 86
    if-ne v8, p1, :cond_4

    .line 88
    :cond_6
    iput-object v7, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 90
    invoke-static {v7}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_7

    .line 96
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 98
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 101
    move-result-object p1

    .line 102
    iget-boolean p2, p0, Landroidx/constraintlayout/motion/widget/s;->q:Z

    .line 104
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/u;->D(Z)V

    .line 107
    :cond_7
    :goto_3
    return-void

    .line 108
    :cond_8
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->f:Landroidx/constraintlayout/motion/widget/s$b;

    .line 110
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s;->g:Ljava/util/ArrayList;

    .line 112
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 115
    move-result v4

    .line 116
    :cond_9
    :goto_4
    if-ge v5, v4, :cond_a

    .line 118
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    move-result-object v6

    .line 122
    add-int/lit8 v5, v5, 0x1

    .line 124
    check-cast v6, Landroidx/constraintlayout/motion/widget/s$b;

    .line 126
    invoke-static {v6}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 129
    move-result v7

    .line 130
    if-ne v7, p2, :cond_9

    .line 132
    move-object p1, v6

    .line 133
    goto :goto_4

    .line 134
    :cond_a
    new-instance p2, Landroidx/constraintlayout/motion/widget/s$b;

    .line 136
    invoke-direct {p2, p0, p1}, Landroidx/constraintlayout/motion/widget/s$b;-><init>(Landroidx/constraintlayout/motion/widget/s;Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 139
    invoke-static {p2, v0}, Landroidx/constraintlayout/motion/widget/s$b;->d(Landroidx/constraintlayout/motion/widget/s$b;I)I

    .line 142
    invoke-static {p2, v2}, Landroidx/constraintlayout/motion/widget/s$b;->b(Landroidx/constraintlayout/motion/widget/s$b;I)I

    .line 145
    if-eq v0, v1, :cond_b

    .line 147
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 149
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    :cond_b
    iput-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 154
    return-void
.end method

.method p(III)Landroidx/constraintlayout/widget/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->b:Landroidx/constraintlayout/widget/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/widget/j;->e(III)I

    .line 8
    move-result p2

    .line 9
    const/4 p3, -0x1

    .line 10
    if-eq p2, p3, :cond_0

    .line 12
    move p1, p2

    .line 13
    :cond_0
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 15
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object p2

    .line 19
    if-nez p2, :cond_1

    .line 21
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    move-result-object p2

    .line 27
    invoke-static {p2, p1}, Landroidx/constraintlayout/motion/widget/c;->i(Landroid/content/Context;I)Ljava/lang/String;

    .line 30
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 36
    move-result p2

    .line 37
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroidx/constraintlayout/widget/e;

    .line 43
    return-object p1

    .line 44
    :cond_1
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 46
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Landroidx/constraintlayout/widget/e;

    .line 52
    return-object p1
.end method

.method public p0(Landroidx/constraintlayout/motion/widget/s$b;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object p1

    .line 17
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/s;->q:Z

    .line 19
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/u;->D(Z)V

    .line 22
    :cond_0
    return-void
.end method

.method public q(Landroid/content/Context;Ljava/lang/String;)Landroidx/constraintlayout/widget/e;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 30
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 32
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroidx/constraintlayout/widget/e;

    .line 38
    return-object p1

    .line 39
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return-object p1
.end method

.method q0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/u;->H()V

    .line 20
    :cond_0
    return-void
.end method

.method public r()[I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 6
    move-result v0

    .line 7
    new-array v1, v0, [I

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 12
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s;->h:Landroid/util/SparseArray;

    .line 14
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 17
    move-result v3

    .line 18
    aput v3, v1, v2

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-object v1
.end method

.method public s()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/s$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 3
    return-object v0
.end method

.method s0()Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :cond_0
    const/4 v4, 0x1

    .line 10
    if-ge v3, v1, :cond_1

    .line 12
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v5

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 18
    check-cast v5, Landroidx/constraintlayout/motion/widget/s$b;

    .line 20
    invoke-static {v5}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 23
    move-result-object v5

    .line 24
    if-eqz v5, :cond_0

    .line 26
    return v4

    .line 27
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 29
    if-eqz v0, :cond_2

    .line 31
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->l(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/u;

    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    return v4

    .line 38
    :cond_2
    return v2
.end method

.method public t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->j(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/motion/widget/s;->k:I

    .line 12
    return v0
.end method

.method public t0(Landroidx/constraintlayout/motion/widget/MotionLayout;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    iget-object p1, p1, Landroidx/constraintlayout/motion/widget/MotionLayout;->H:Landroidx/constraintlayout/motion/widget/s;

    .line 7
    if-ne p1, p0, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method u()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public varargs u0(I[Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->r:Landroidx/constraintlayout/motion/widget/z;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/motion/widget/z;->m(I[Landroid/view/View;)V

    .line 6
    return-void
.end method

.method public x()Landroid/view/animation/Interpolator;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->g(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x2

    .line 8
    if-eq v0, v1, :cond_7

    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq v0, v1, :cond_6

    .line 13
    if-eqz v0, :cond_5

    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_4

    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_3

    .line 21
    const/4 v1, 0x4

    .line 22
    if-eq v0, v1, :cond_2

    .line 24
    const/4 v1, 0x5

    .line 25
    if-eq v0, v1, :cond_1

    .line 27
    const/4 v1, 0x6

    .line 28
    if-eq v0, v1, :cond_0

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v0, Landroid/view/animation/AnticipateInterpolator;

    .line 34
    invoke-direct {v0}, Landroid/view/animation/AnticipateInterpolator;-><init>()V

    .line 37
    return-object v0

    .line 38
    :cond_1
    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    .line 40
    invoke-direct {v0}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 43
    return-object v0

    .line 44
    :cond_2
    new-instance v0, Landroid/view/animation/BounceInterpolator;

    .line 46
    invoke-direct {v0}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 49
    return-object v0

    .line 50
    :cond_3
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 52
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 55
    return-object v0

    .line 56
    :cond_4
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 58
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 61
    return-object v0

    .line 62
    :cond_5
    new-instance v0, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 64
    invoke-direct {v0}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 67
    return-object v0

    .line 68
    :cond_6
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 70
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->h(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/lang/String;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Landroidx/constraintlayout/motion/widget/s$a;

    .line 80
    invoke-direct {v1, p0, v0}, Landroidx/constraintlayout/motion/widget/s$a;-><init>(Landroidx/constraintlayout/motion/widget/s;Landroidx/constraintlayout/core/motion/utils/d;)V

    .line 83
    return-object v1

    .line 84
    :cond_7
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 86
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 89
    move-result-object v0

    .line 90
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 92
    invoke-static {v1}, Landroidx/constraintlayout/motion/widget/s$b;->i(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 95
    move-result v1

    .line 96
    invoke-static {v0, v1}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 99
    move-result-object v0

    .line 100
    return-object v0
.end method

.method y(Landroid/content/Context;III)Landroidx/constraintlayout/motion/widget/f;
    .locals 11

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->f(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    move v3, v2

    .line 17
    :cond_1
    if-ge v3, v1, :cond_4

    .line 19
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v4

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 25
    check-cast v4, Landroidx/constraintlayout/motion/widget/i;

    .line 27
    invoke-virtual {v4}, Landroidx/constraintlayout/motion/widget/i;->e()Ljava/util/Set;

    .line 30
    move-result-object v5

    .line 31
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 34
    move-result-object v5

    .line 35
    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_1

    .line 41
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Ljava/lang/Integer;

    .line 47
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 50
    move-result v7

    .line 51
    if-ne p3, v7, :cond_2

    .line 53
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 56
    move-result v6

    .line 57
    invoke-virtual {v4, v6}, Landroidx/constraintlayout/motion/widget/i;->d(I)Ljava/util/ArrayList;

    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 64
    move-result v7

    .line 65
    move v8, v2

    .line 66
    :cond_3
    if-ge v8, v7, :cond_2

    .line 68
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    move-result-object v9

    .line 72
    add-int/lit8 v8, v8, 0x1

    .line 74
    check-cast v9, Landroidx/constraintlayout/motion/widget/f;

    .line 76
    iget v10, v9, Landroidx/constraintlayout/motion/widget/f;->a:I

    .line 78
    if-ne v10, p4, :cond_3

    .line 80
    iget v10, v9, Landroidx/constraintlayout/motion/widget/f;->d:I

    .line 82
    if-ne v10, p2, :cond_3

    .line 84
    return-object v9

    .line 85
    :cond_4
    return-object v0
.end method

.method public z(Landroidx/constraintlayout/motion/widget/o;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s;->f:Landroidx/constraintlayout/motion/widget/s$b;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->f(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v2

    .line 18
    :goto_0
    if-ge v1, v2, :cond_1

    .line 20
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v3

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    check-cast v3, Landroidx/constraintlayout/motion/widget/i;

    .line 28
    invoke-virtual {v3, p1}, Landroidx/constraintlayout/motion/widget/i;->b(Landroidx/constraintlayout/motion/widget/o;)V

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->f(Landroidx/constraintlayout/motion/widget/s$b;)Ljava/util/ArrayList;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    move-result v2

    .line 40
    :goto_1
    if-ge v1, v2, :cond_1

    .line 42
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v3

    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 48
    check-cast v3, Landroidx/constraintlayout/motion/widget/i;

    .line 50
    invoke-virtual {v3, p1}, Landroidx/constraintlayout/motion/widget/i;->b(Landroidx/constraintlayout/motion/widget/o;)V

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    return-void
.end method
