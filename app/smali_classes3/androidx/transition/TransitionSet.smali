.class public Landroidx/transition/TransitionSet;
.super Landroidx/transition/Transition;
.source "TransitionSet.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/TransitionSet$c;
    }
.end annotation


# static fields
.field private static final L2:I = 0x1

.field private static final M2:I = 0x2

.field private static final N2:I = 0x4

.field private static final O2:I = 0x8

.field public static final P2:I = 0x0

.field public static final Q2:I = 0x1


# instance fields
.field F2:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/transition/Transition;",
            ">;"
        }
    .end annotation
.end field

.field private G2:Z

.field H2:I

.field I2:Z

.field private J2:I

.field private K2:[Landroidx/transition/Transition;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/transition/Transition;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Landroidx/transition/TransitionSet;->G2:Z

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/transition/TransitionSet;->I2:Z

    .line 5
    iput v0, p0, Landroidx/transition/TransitionSet;->J2:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .prologue
    .line 6
    invoke-direct {p0, p1, p2}, Landroidx/transition/Transition;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Landroidx/transition/TransitionSet;->G2:Z

    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Landroidx/transition/TransitionSet;->I2:Z

    .line 10
    iput v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 11
    sget-object v1, Landroidx/transition/t;->i:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 12
    check-cast p2, Landroid/content/res/XmlResourceParser;

    const-string v1, "transitionOrdering"

    invoke-static {p1, p2, v1, v0, v0}, Landroidx/core/content/res/n;->k(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;II)I

    move-result p2

    .line 13
    invoke-virtual {p0, p2}, Landroidx/transition/TransitionSet;->k1(I)Landroidx/transition/TransitionSet;

    .line 14
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private U0(Landroidx/transition/Transition;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    iput-object p0, p1, Landroidx/transition/Transition;->r:Landroidx/transition/TransitionSet;

    .line 8
    return-void
.end method

.method private Z0(J)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 11
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/transition/Transition;

    .line 19
    iget-wide v2, v2, Landroidx/transition/Transition;->Q:J

    .line 21
    cmp-long v2, v2, p1

    .line 23
    if-lez v2, :cond_0

    .line 25
    sub-int/2addr v1, v0

    .line 26
    return v1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 32
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 35
    move-result p1

    .line 36
    sub-int/2addr p1, v0

    .line 37
    return p1
.end method

.method private h1([Landroidx/transition/Transition;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 5
    iput-object p1, p0, Landroidx/transition/TransitionSet;->K2:[Landroidx/transition/Transition;

    .line 7
    return-void
.end method

.method private m1()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Landroidx/transition/TransitionSet$c;

    .line 3
    invoke-direct {v0, p0}, Landroidx/transition/TransitionSet$c;-><init>(Landroidx/transition/TransitionSet;)V

    .line 6
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_0

    .line 15
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v4

    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 21
    check-cast v4, Landroidx/transition/Transition;

    .line 23
    invoke-virtual {v4, v0}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 32
    move-result v0

    .line 33
    iput v0, p0, Landroidx/transition/TransitionSet;->H2:I

    .line 35
    return-void
.end method

.method private n1()[Landroidx/transition/Transition;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/TransitionSet;->K2:[Landroidx/transition/Transition;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Landroidx/transition/TransitionSet;->K2:[Landroidx/transition/Transition;

    .line 6
    if-nez v0, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v0

    .line 14
    new-array v0, v0, [Landroidx/transition/Transition;

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, [Landroidx/transition/Transition;

    .line 24
    return-object v0
.end method


# virtual methods
.method protected B0()V
    .locals 5
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/transition/Transition;->M0()V

    .line 12
    invoke-virtual {p0}, Landroidx/transition/Transition;->v()V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0}, Landroidx/transition/TransitionSet;->m1()V

    .line 19
    iget-boolean v0, p0, Landroidx/transition/TransitionSet;->G2:Z

    .line 21
    const/4 v1, 0x0

    .line 22
    if-nez v0, :cond_2

    .line 24
    const/4 v0, 0x1

    .line 25
    :goto_0
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 27
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 30
    move-result v2

    .line 31
    if-ge v0, v2, :cond_1

    .line 33
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 35
    add-int/lit8 v3, v0, -0x1

    .line 37
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroidx/transition/Transition;

    .line 43
    iget-object v3, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Landroidx/transition/Transition;

    .line 51
    new-instance v4, Landroidx/transition/TransitionSet$a;

    .line 53
    invoke-direct {v4, p0, v3}, Landroidx/transition/TransitionSet$a;-><init>(Landroidx/transition/TransitionSet;Landroidx/transition/Transition;)V

    .line 56
    invoke-virtual {v2, v4}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 59
    add-int/lit8 v0, v0, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 64
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Landroidx/transition/Transition;

    .line 70
    if-eqz v0, :cond_3

    .line 72
    invoke-virtual {v0}, Landroidx/transition/Transition;->B0()V

    .line 75
    return-void

    .line 76
    :cond_2
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 78
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 81
    move-result v2

    .line 82
    :goto_1
    if-ge v1, v2, :cond_3

    .line 84
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 87
    move-result-object v3

    .line 88
    add-int/lit8 v1, v1, 0x1

    .line 90
    check-cast v3, Landroidx/transition/Transition;

    .line 92
    invoke-virtual {v3}, Landroidx/transition/Transition;->B0()V

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    return-void
.end method

.method public C(IZ)Landroidx/transition/Transition;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1, p2}, Landroidx/transition/Transition;->C(IZ)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/transition/Transition;->C(IZ)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method C0(Z)V
    .locals 3

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/transition/Transition;->w:Z

    .line 3
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroidx/transition/Transition;

    .line 20
    invoke-virtual {v2, p1}, Landroidx/transition/Transition;->C0(Z)V

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public D(Landroid/view/View;Z)Landroidx/transition/Transition;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1, p2}, Landroidx/transition/Transition;->D(Landroid/view/View;Z)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/transition/Transition;->D(Landroid/view/View;Z)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method D0(JJ)V
    .locals 19
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-wide/from16 v3, p3

    .line 7
    iget-wide v5, v0, Landroidx/transition/Transition;->L:J

    .line 9
    iget-object v7, v0, Landroidx/transition/Transition;->r:Landroidx/transition/TransitionSet;

    .line 11
    const-wide/16 v8, 0x0

    .line 13
    if-eqz v7, :cond_1

    .line 15
    cmp-long v7, v1, v8

    .line 17
    if-gez v7, :cond_0

    .line 19
    cmp-long v7, v3, v8

    .line 21
    if-ltz v7, :cond_f

    .line 23
    :cond_0
    cmp-long v7, v1, v5

    .line 25
    if-lez v7, :cond_1

    .line 27
    cmp-long v7, v3, v5

    .line 29
    if-lez v7, :cond_1

    .line 31
    goto/16 :goto_5

    .line 33
    :cond_1
    cmp-long v7, v1, v3

    .line 35
    const/4 v10, 0x1

    .line 36
    const/4 v11, 0x0

    .line 37
    if-gez v7, :cond_2

    .line 39
    move v12, v10

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    move v12, v11

    .line 42
    :goto_0
    cmp-long v13, v1, v8

    .line 44
    if-ltz v13, :cond_3

    .line 46
    cmp-long v14, v3, v8

    .line 48
    if-ltz v14, :cond_4

    .line 50
    :cond_3
    cmp-long v14, v1, v5

    .line 52
    if-gtz v14, :cond_5

    .line 54
    cmp-long v14, v3, v5

    .line 56
    if-lez v14, :cond_5

    .line 58
    :cond_4
    iput-boolean v11, v0, Landroidx/transition/Transition;->B:Z

    .line 60
    sget-object v14, Landroidx/transition/Transition$k;->a:Landroidx/transition/Transition$k;

    .line 62
    invoke-virtual {v0, v14, v12}, Landroidx/transition/Transition;->p0(Landroidx/transition/Transition$k;Z)V

    .line 65
    :cond_5
    iget-boolean v14, v0, Landroidx/transition/TransitionSet;->G2:Z

    .line 67
    if-eqz v14, :cond_7

    .line 69
    :goto_1
    iget-object v7, v0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 71
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 74
    move-result v7

    .line 75
    if-ge v11, v7, :cond_6

    .line 77
    iget-object v7, v0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 79
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v7

    .line 83
    check-cast v7, Landroidx/transition/Transition;

    .line 85
    invoke-virtual {v7, v1, v2, v3, v4}, Landroidx/transition/Transition;->D0(JJ)V

    .line 88
    add-int/lit8 v11, v11, 0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_6
    move-wide/from16 v16, v8

    .line 93
    goto :goto_4

    .line 94
    :cond_7
    invoke-direct {v0, v3, v4}, Landroidx/transition/TransitionSet;->Z0(J)I

    .line 97
    move-result v11

    .line 98
    if-ltz v7, :cond_9

    .line 100
    :goto_2
    iget-object v7, v0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 102
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 105
    move-result v7

    .line 106
    if-ge v11, v7, :cond_6

    .line 108
    iget-object v7, v0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 110
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 113
    move-result-object v7

    .line 114
    check-cast v7, Landroidx/transition/Transition;

    .line 116
    iget-wide v14, v7, Landroidx/transition/Transition;->Q:J

    .line 118
    move-wide/from16 v16, v8

    .line 120
    sub-long v8, v1, v14

    .line 122
    cmp-long v18, v8, v16

    .line 124
    if-gez v18, :cond_8

    .line 126
    goto :goto_4

    .line 127
    :cond_8
    sub-long v14, v3, v14

    .line 129
    invoke-virtual {v7, v8, v9, v14, v15}, Landroidx/transition/Transition;->D0(JJ)V

    .line 132
    add-int/lit8 v11, v11, 0x1

    .line 134
    move-wide/from16 v8, v16

    .line 136
    goto :goto_2

    .line 137
    :cond_9
    move-wide/from16 v16, v8

    .line 139
    :goto_3
    if-ltz v11, :cond_b

    .line 141
    iget-object v7, v0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 143
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    move-result-object v7

    .line 147
    check-cast v7, Landroidx/transition/Transition;

    .line 149
    iget-wide v8, v7, Landroidx/transition/Transition;->Q:J

    .line 151
    sub-long v14, v1, v8

    .line 153
    sub-long v8, v3, v8

    .line 155
    invoke-virtual {v7, v14, v15, v8, v9}, Landroidx/transition/Transition;->D0(JJ)V

    .line 158
    cmp-long v7, v14, v16

    .line 160
    if-ltz v7, :cond_a

    .line 162
    goto :goto_4

    .line 163
    :cond_a
    add-int/lit8 v11, v11, -0x1

    .line 165
    goto :goto_3

    .line 166
    :cond_b
    :goto_4
    iget-object v7, v0, Landroidx/transition/Transition;->r:Landroidx/transition/TransitionSet;

    .line 168
    if-eqz v7, :cond_f

    .line 170
    cmp-long v1, v1, v5

    .line 172
    if-lez v1, :cond_c

    .line 174
    cmp-long v2, v3, v5

    .line 176
    if-lez v2, :cond_d

    .line 178
    :cond_c
    if-gez v13, :cond_f

    .line 180
    cmp-long v2, v3, v16

    .line 182
    if-ltz v2, :cond_f

    .line 184
    :cond_d
    if-lez v1, :cond_e

    .line 186
    iput-boolean v10, v0, Landroidx/transition/Transition;->B:Z

    .line 188
    :cond_e
    sget-object v1, Landroidx/transition/Transition$k;->b:Landroidx/transition/Transition$k;

    .line 190
    invoke-virtual {v0, v1, v12}, Landroidx/transition/Transition;->p0(Landroidx/transition/Transition$k;Z)V

    .line 193
    :cond_f
    :goto_5
    return-void
.end method

.method public E(Ljava/lang/Class;Z)Landroidx/transition/Transition;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;Z)",
            "Landroidx/transition/Transition;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1, p2}, Landroidx/transition/Transition;->E(Ljava/lang/Class;Z)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/transition/Transition;->E(Ljava/lang/Class;Z)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public bridge synthetic F0(J)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/transition/TransitionSet;->i1(J)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public G(Ljava/lang/String;Z)Landroidx/transition/Transition;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1, p2}, Landroidx/transition/Transition;->G(Ljava/lang/String;Z)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/transition/Transition;->G(Ljava/lang/String;Z)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public G0(Landroidx/transition/Transition$f;)V
    .locals 3

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->G0(Landroidx/transition/Transition$f;)V

    .line 4
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 6
    or-int/lit8 v0, v0, 0x8

    .line 8
    iput v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 10
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_0

    .line 19
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/transition/Transition;

    .line 27
    invoke-virtual {v2, p1}, Landroidx/transition/Transition;->G0(Landroidx/transition/Transition$f;)V

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public bridge synthetic H0(Landroid/animation/TimeInterpolator;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->j1(Landroid/animation/TimeInterpolator;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public J0(Landroidx/transition/PathMotion;)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->J0(Landroidx/transition/PathMotion;)V

    .line 4
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 6
    or-int/lit8 v0, v0, 0x4

    .line 8
    iput v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 10
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result v1

    .line 21
    if-ge v0, v1, :cond_0

    .line 23
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 25
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroidx/transition/Transition;

    .line 31
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->J0(Landroidx/transition/PathMotion;)V

    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method

.method K(Landroid/view/ViewGroup;)V
    .locals 4
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->K(Landroid/view/ViewGroup;)V

    .line 4
    invoke-direct {p0}, Landroidx/transition/TransitionSet;->n1()[Landroidx/transition/Transition;

    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_0

    .line 17
    aget-object v3, v0, v2

    .line 19
    invoke-virtual {v3, p1}, Landroidx/transition/Transition;->K(Landroid/view/ViewGroup;)V

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-direct {p0, v0}, Landroidx/transition/TransitionSet;->h1([Landroidx/transition/Transition;)V

    .line 28
    return-void
.end method

.method public K0(Landroidx/transition/d0;)V
    .locals 3

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/transition/Transition;->F:Landroidx/transition/d0;

    .line 3
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 5
    or-int/lit8 v0, v0, 0x2

    .line 7
    iput v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 9
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_0

    .line 18
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/transition/Transition;

    .line 26
    invoke-virtual {v2, p1}, Landroidx/transition/Transition;->K0(Landroidx/transition/d0;)V

    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public bridge synthetic L0(J)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/transition/TransitionSet;->l1(J)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method N0(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->N0(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v2

    .line 12
    if-ge v1, v2, :cond_0

    .line 14
    const-string v2, "\n"

    .line 16
    invoke-static {v0, v2}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    move-result-object v0

    .line 20
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 22
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroidx/transition/Transition;

    .line 28
    const-string v3, "  "

    .line 30
    invoke-static {p1, v3}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v2, v3}, Landroidx/transition/Transition;->N0(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object v0
.end method

.method public O0(Landroidx/transition/Transition$j;)Landroidx/transition/TransitionSet;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 4
    return-object p0
.end method

.method public P0(I)Landroidx/transition/TransitionSet;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->d(I)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/Transition;->d(I)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public Q0(Landroid/view/View;)Landroidx/transition/TransitionSet;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->e(Landroid/view/View;)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/transition/Transition;->f:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    return-object p0
.end method

.method public R0(Ljava/lang/Class;)Landroidx/transition/TransitionSet;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Landroidx/transition/TransitionSet;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->f(Ljava/lang/Class;)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/Transition;->f(Ljava/lang/Class;)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public S0(Ljava/lang/String;)Landroidx/transition/TransitionSet;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->g(Ljava/lang/String;)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/Transition;->g(Ljava/lang/String;)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/transition/TransitionSet;->U0(Landroidx/transition/Transition;)V

    .line 4
    iget-wide v0, p0, Landroidx/transition/Transition;->c:J

    .line 6
    const-wide/16 v2, 0x0

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-ltz v2, :cond_0

    .line 12
    invoke-virtual {p1, v0, v1}, Landroidx/transition/Transition;->F0(J)Landroidx/transition/Transition;

    .line 15
    :cond_0
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 17
    and-int/lit8 v0, v0, 0x1

    .line 19
    if-eqz v0, :cond_1

    .line 21
    invoke-virtual {p0}, Landroidx/transition/Transition;->O()Landroid/animation/TimeInterpolator;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Landroidx/transition/Transition;->H0(Landroid/animation/TimeInterpolator;)Landroidx/transition/Transition;

    .line 28
    :cond_1
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 30
    and-int/lit8 v0, v0, 0x2

    .line 32
    if-eqz v0, :cond_2

    .line 34
    invoke-virtual {p0}, Landroidx/transition/Transition;->S()Landroidx/transition/d0;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Landroidx/transition/Transition;->K0(Landroidx/transition/d0;)V

    .line 41
    :cond_2
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 43
    and-int/lit8 v0, v0, 0x4

    .line 45
    if-eqz v0, :cond_3

    .line 47
    invoke-virtual {p0}, Landroidx/transition/Transition;->R()Landroidx/transition/PathMotion;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p1, v0}, Landroidx/transition/Transition;->J0(Landroidx/transition/PathMotion;)V

    .line 54
    :cond_3
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 56
    and-int/lit8 v0, v0, 0x8

    .line 58
    if-eqz v0, :cond_4

    .line 60
    invoke-virtual {p0}, Landroidx/transition/Transition;->N()Landroidx/transition/Transition$f;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1, v0}, Landroidx/transition/Transition;->G0(Landroidx/transition/Transition$f;)V

    .line 67
    :cond_4
    return-object p0
.end method

.method public V0()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/transition/TransitionSet;->G2:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    return v0
.end method

.method public X0(I)Landroidx/transition/Transition;
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroidx/transition/Transition;

    .line 20
    return-object p1

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public Y0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a1(Landroidx/transition/Transition$j;)Landroidx/transition/TransitionSet;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->u0(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 4
    return-object p0
.end method

.method public b1(I)Landroidx/transition/TransitionSet;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->v0(I)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/Transition;->v0(I)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public bridge synthetic c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->O0(Landroidx/transition/Transition$j;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c1(Landroid/view/View;)Landroidx/transition/TransitionSet;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->w0(Landroid/view/View;)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/transition/Transition;->f:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 29
    return-object p0
.end method

.method protected cancel()V
    .locals 4
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/transition/Transition;->cancel()V

    .line 4
    invoke-direct {p0}, Landroidx/transition/TransitionSet;->n1()[Landroidx/transition/Transition;

    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_0

    .line 17
    aget-object v3, v0, v2

    .line 19
    invoke-virtual {v3}, Landroidx/transition/Transition;->cancel()V

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-direct {p0, v0}, Landroidx/transition/TransitionSet;->h1([Landroidx/transition/Transition;)V

    .line 28
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/transition/TransitionSet;->r()Landroidx/transition/Transition;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic d(I)Landroidx/transition/Transition;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->P0(I)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method d0()Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 11
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/transition/Transition;

    .line 19
    invoke-virtual {v2}, Landroidx/transition/Transition;->d0()Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v0
.end method

.method public d1(Ljava/lang/Class;)Landroidx/transition/TransitionSet;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Landroidx/transition/TransitionSet;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->x0(Ljava/lang/Class;)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/Transition;->x0(Ljava/lang/Class;)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public bridge synthetic e(Landroid/view/View;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->Q0(Landroid/view/View;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e0()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 11
    iget-object v3, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Landroidx/transition/Transition;

    .line 19
    invoke-virtual {v3}, Landroidx/transition/Transition;->e0()Z

    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 25
    return v1

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x1

    .line 30
    return v0
.end method

.method public e1(Ljava/lang/String;)Landroidx/transition/TransitionSet;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/transition/Transition;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/transition/Transition;->y0(Ljava/lang/String;)Landroidx/transition/Transition;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/Transition;->y0(Ljava/lang/String;)Landroidx/transition/Transition;

    .line 27
    return-object p0
.end method

.method public bridge synthetic f(Ljava/lang/Class;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->R0(Ljava/lang/Class;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f1(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p1, Landroidx/transition/Transition;->r:Landroidx/transition/TransitionSet;

    .line 9
    return-object p0
.end method

.method public bridge synthetic g(Ljava/lang/String;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->S0(Ljava/lang/String;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i1(J)Landroidx/transition/TransitionSet;
    .locals 3

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/transition/Transition;->c:J

    .line 3
    const-wide/16 v0, 0x0

    .line 5
    cmp-long v0, p1, v0

    .line 7
    if-ltz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    if-ge v1, v0, :cond_0

    .line 20
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 22
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroidx/transition/Transition;

    .line 28
    invoke-virtual {v2, p1, p2}, Landroidx/transition/Transition;->F0(J)Landroidx/transition/Transition;

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-object p0
.end method

.method public j1(Landroid/animation/TimeInterpolator;)Landroidx/transition/TransitionSet;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Landroidx/transition/TransitionSet;->J2:I

    .line 7
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_0

    .line 18
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/transition/Transition;

    .line 26
    invoke-virtual {v2, p1}, Landroidx/transition/Transition;->H0(Landroid/animation/TimeInterpolator;)Landroidx/transition/Transition;

    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/Transition;->H0(Landroid/animation/TimeInterpolator;)Landroidx/transition/Transition;

    .line 35
    return-object p0
.end method

.method public k1(I)Landroidx/transition/TransitionSet;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Landroidx/transition/TransitionSet;->G2:Z

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 12
    const-string v1, "Invalid parameter for TransitionSet ordering: "

    .line 14
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-direct {v0, p1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0

    .line 22
    :cond_1
    iput-boolean v0, p0, Landroidx/transition/TransitionSet;->G2:Z

    .line 24
    return-object p0
.end method

.method public l(Landroidx/transition/g0;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/transition/Transition;->h0(Landroid/view/View;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 18
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    check-cast v3, Landroidx/transition/Transition;

    .line 26
    iget-object v4, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 28
    invoke-virtual {v3, v4}, Landroidx/transition/Transition;->h0(Landroid/view/View;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 34
    invoke-virtual {v3, p1}, Landroidx/transition/Transition;->l(Landroidx/transition/g0;)V

    .line 37
    iget-object v4, p1, Landroidx/transition/g0;->c:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void
.end method

.method public l1(J)Landroidx/transition/TransitionSet;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/transition/Transition;->L0(J)Landroidx/transition/Transition;

    .line 4
    return-object p0
.end method

.method n(Landroidx/transition/g0;)V
    .locals 3

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->n(Landroidx/transition/g0;)V

    .line 4
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/transition/Transition;

    .line 21
    invoke-virtual {v2, p1}, Landroidx/transition/Transition;->n(Landroidx/transition/g0;)V

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public o(Landroidx/transition/g0;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/transition/Transition;->h0(Landroid/view/View;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 18
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    check-cast v3, Landroidx/transition/Transition;

    .line 26
    iget-object v4, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 28
    invoke-virtual {v3, v4}, Landroidx/transition/Transition;->h0(Landroid/view/View;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 34
    invoke-virtual {v3, p1}, Landroidx/transition/Transition;->o(Landroidx/transition/g0;)V

    .line 37
    iget-object v4, p1, Landroidx/transition/g0;->c:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void
.end method

.method public r()Landroidx/transition/Transition;
    .locals 4

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/transition/Transition;->r()Landroidx/transition/Transition;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/transition/TransitionSet;

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    iput-object v1, v0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 14
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v1, :cond_0

    .line 23
    iget-object v3, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 25
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Landroidx/transition/Transition;

    .line 31
    invoke-virtual {v3}, Landroidx/transition/Transition;->r()Landroidx/transition/Transition;

    .line 34
    move-result-object v3

    .line 35
    invoke-direct {v0, v3}, Landroidx/transition/TransitionSet;->U0(Landroidx/transition/Transition;)V

    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object v0
.end method

.method public r0(Landroid/view/View;)V
    .locals 3
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->r0(Landroid/view/View;)V

    .line 4
    iget-object v0, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/transition/Transition;

    .line 21
    invoke-virtual {v2, p1}, Landroidx/transition/Transition;->r0(Landroid/view/View;)V

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method t(Landroid/view/ViewGroup;Landroidx/transition/h0;Landroidx/transition/h0;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "Landroidx/transition/h0;",
            "Landroidx/transition/h0;",
            "Ljava/util/ArrayList<",
            "Landroidx/transition/g0;",
            ">;",
            "Ljava/util/ArrayList<",
            "Landroidx/transition/g0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/transition/Transition;->V()J

    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_3

    .line 14
    iget-object v4, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    move-object v5, v4

    .line 21
    check-cast v5, Landroidx/transition/Transition;

    .line 23
    const-wide/16 v6, 0x0

    .line 25
    cmp-long v4, v0, v6

    .line 27
    if-lez v4, :cond_0

    .line 29
    iget-boolean v4, p0, Landroidx/transition/TransitionSet;->G2:Z

    .line 31
    if-nez v4, :cond_1

    .line 33
    if-nez v3, :cond_0

    .line 35
    goto :goto_2

    .line 36
    :cond_0
    :goto_1
    move-object v6, p1

    .line 37
    move-object v7, p2

    .line 38
    move-object v8, p3

    .line 39
    move-object v9, p4

    .line 40
    move-object/from16 v10, p5

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    :goto_2
    invoke-virtual {v5}, Landroidx/transition/Transition;->V()J

    .line 46
    move-result-wide v8

    .line 47
    cmp-long v4, v8, v6

    .line 49
    if-lez v4, :cond_2

    .line 51
    add-long/2addr v8, v0

    .line 52
    invoke-virtual {v5, v8, v9}, Landroidx/transition/Transition;->L0(J)Landroidx/transition/Transition;

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-virtual {v5, v0, v1}, Landroidx/transition/Transition;->L0(J)Landroidx/transition/Transition;

    .line 59
    goto :goto_1

    .line 60
    :goto_3
    invoke-virtual/range {v5 .. v10}, Landroidx/transition/Transition;->t(Landroid/view/ViewGroup;Landroidx/transition/h0;Landroidx/transition/h0;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    return-void
.end method

.method t0()V
    .locals 7
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/transition/Transition;->L:J

    .line 5
    new-instance v0, Landroidx/transition/TransitionSet$b;

    .line 7
    invoke-direct {v0, p0}, Landroidx/transition/TransitionSet$b;-><init>(Landroidx/transition/TransitionSet;)V

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_1

    .line 19
    iget-object v2, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/transition/Transition;

    .line 27
    invoke-virtual {v2, v0}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 30
    invoke-virtual {v2}, Landroidx/transition/Transition;->t0()V

    .line 33
    iget-wide v3, v2, Landroidx/transition/Transition;->L:J

    .line 35
    iget-boolean v5, p0, Landroidx/transition/TransitionSet;->G2:Z

    .line 37
    if-eqz v5, :cond_0

    .line 39
    iget-wide v5, p0, Landroidx/transition/Transition;->L:J

    .line 41
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 44
    move-result-wide v2

    .line 45
    iput-wide v2, p0, Landroidx/transition/Transition;->L:J

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    iget-wide v5, p0, Landroidx/transition/Transition;->L:J

    .line 50
    iput-wide v5, v2, Landroidx/transition/Transition;->Q:J

    .line 52
    add-long/2addr v5, v3

    .line 53
    iput-wide v5, p0, Landroidx/transition/Transition;->L:J

    .line 55
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-void
.end method

.method public bridge synthetic u0(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->a1(Landroidx/transition/Transition$j;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic v0(I)Landroidx/transition/Transition;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->b1(I)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic w0(Landroid/view/View;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->c1(Landroid/view/View;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic x0(Ljava/lang/Class;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->d1(Ljava/lang/Class;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic y0(Ljava/lang/String;)Landroidx/transition/Transition;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/TransitionSet;->e1(Ljava/lang/String;)Landroidx/transition/TransitionSet;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z0(Landroid/view/View;)V
    .locals 4
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/transition/Transition;->z0(Landroid/view/View;)V

    .line 4
    invoke-direct {p0}, Landroidx/transition/TransitionSet;->n1()[Landroidx/transition/Transition;

    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Landroidx/transition/TransitionSet;->F2:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_0

    .line 17
    aget-object v3, v0, v2

    .line 19
    invoke-virtual {v3, p1}, Landroidx/transition/Transition;->z0(Landroid/view/View;)V

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-direct {p0, v0}, Landroidx/transition/TransitionSet;->h1([Landroidx/transition/Transition;)V

    .line 28
    return-void
.end method
