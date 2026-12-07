.class public abstract Landroidx/transition/Visibility;
.super Landroidx/transition/Transition;
.source "Visibility.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/Visibility$d;,
        Landroidx/transition/Visibility$c;,
        Landroidx/transition/Visibility$a;,
        Landroidx/transition/Visibility$b;
    }
.end annotation


# static fields
.field static final G2:Ljava/lang/String;

.field private static final H2:Ljava/lang/String;

.field private static final I2:Ljava/lang/String;

.field public static final J2:I = 0x1

.field public static final K2:I = 0x2

.field private static final L2:[Ljava/lang/String;


# instance fields
.field private F2:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "android:visibility:screenLocation"

    sput-object v0, Landroidx/transition/Visibility;->I2:Ljava/lang/String;

    const-string v0, "android:visibility:parent"

    sput-object v0, Landroidx/transition/Visibility;->H2:Ljava/lang/String;

    const-string v0, "android:visibility:visibility"

    sput-object v0, Landroidx/transition/Visibility;->G2:Ljava/lang/String;

    .line 1
    const-string v0, "android:visibility:visibility"

    .line 3
    const-string v1, "android:visibility:parent"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/transition/Visibility;->L2:[Ljava/lang/String;

    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/transition/Transition;-><init>()V

    const/4 v0, 0x3

    .line 2
    iput v0, p0, Landroidx/transition/Visibility;->F2:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .prologue
    .line 3
    invoke-direct {p0, p1, p2}, Landroidx/transition/Transition;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x3

    .line 4
    iput v0, p0, Landroidx/transition/Visibility;->F2:I

    .line 5
    sget-object v0, Landroidx/transition/t;->e:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 6
    check-cast p2, Landroid/content/res/XmlResourceParser;

    const-string v0, "transitionVisibilityMode"

    const/4 v1, 0x0

    invoke-static {p1, p2, v0, v1, v1}, Landroidx/core/content/res/n;->k(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;II)I

    move-result p2

    .line 7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz p2, :cond_0

    .line 8
    invoke-virtual {p0, p2}, Landroidx/transition/Visibility;->X0(I)V

    :cond_0
    return-void
.end method

.method private O0(Landroidx/transition/g0;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v0

    .line 13
    const-string v2, "android:visibility:visibility"

    .line 15
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget-object v0, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 20
    iget-object v1, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 22
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    move-result-object v1

    .line 26
    const-string v2, "android:visibility:parent"

    .line 28
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    const/4 v0, 0x2

    .line 32
    new-array v0, v0, [I

    .line 34
    iget-object v1, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 36
    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 39
    iget-object p1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 41
    const-string v1, "android:visibility:screenLocation"

    .line 43
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    return-void
.end method

.method private Q0(Landroidx/transition/g0;Landroidx/transition/g0;)Landroidx/transition/Visibility$d;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/transition/Visibility$d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 9
    iput-boolean v1, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, -0x1

    .line 13
    const-string v4, "android:visibility:parent"

    .line 15
    const-string v5, "android:visibility:visibility"

    .line 17
    if-eqz p1, :cond_0

    .line 19
    iget-object v6, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 21
    invoke-interface {v6, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_0

    .line 27
    iget-object v6, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 29
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Ljava/lang/Integer;

    .line 35
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 38
    move-result v6

    .line 39
    iput v6, v0, Landroidx/transition/Visibility$d;->c:I

    .line 41
    iget-object v6, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 43
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Landroid/view/ViewGroup;

    .line 49
    iput-object v6, v0, Landroidx/transition/Visibility$d;->e:Landroid/view/ViewGroup;

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iput v3, v0, Landroidx/transition/Visibility$d;->c:I

    .line 54
    iput-object v2, v0, Landroidx/transition/Visibility$d;->e:Landroid/view/ViewGroup;

    .line 56
    :goto_0
    if-eqz p2, :cond_1

    .line 58
    iget-object v6, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 60
    invoke-interface {v6, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_1

    .line 66
    iget-object v2, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 68
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Ljava/lang/Integer;

    .line 74
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 77
    move-result v2

    .line 78
    iput v2, v0, Landroidx/transition/Visibility$d;->d:I

    .line 80
    iget-object v2, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 82
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Landroid/view/ViewGroup;

    .line 88
    iput-object v2, v0, Landroidx/transition/Visibility$d;->f:Landroid/view/ViewGroup;

    .line 90
    goto :goto_1

    .line 91
    :cond_1
    iput v3, v0, Landroidx/transition/Visibility$d;->d:I

    .line 93
    iput-object v2, v0, Landroidx/transition/Visibility$d;->f:Landroid/view/ViewGroup;

    .line 95
    :goto_1
    const/4 v2, 0x1

    .line 96
    if-eqz p1, :cond_6

    .line 98
    if-eqz p2, :cond_6

    .line 100
    iget p1, v0, Landroidx/transition/Visibility$d;->c:I

    .line 102
    iget p2, v0, Landroidx/transition/Visibility$d;->d:I

    .line 104
    if-ne p1, p2, :cond_2

    .line 106
    iget-object v3, v0, Landroidx/transition/Visibility$d;->e:Landroid/view/ViewGroup;

    .line 108
    iget-object v4, v0, Landroidx/transition/Visibility$d;->f:Landroid/view/ViewGroup;

    .line 110
    if-ne v3, v4, :cond_2

    .line 112
    goto :goto_2

    .line 113
    :cond_2
    if-eq p1, p2, :cond_4

    .line 115
    if-nez p1, :cond_3

    .line 117
    iput-boolean v1, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 119
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 121
    return-object v0

    .line 122
    :cond_3
    if-nez p2, :cond_8

    .line 124
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 126
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 128
    return-object v0

    .line 129
    :cond_4
    iget-object p1, v0, Landroidx/transition/Visibility$d;->f:Landroid/view/ViewGroup;

    .line 131
    if-nez p1, :cond_5

    .line 133
    iput-boolean v1, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 135
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 137
    return-object v0

    .line 138
    :cond_5
    iget-object p1, v0, Landroidx/transition/Visibility$d;->e:Landroid/view/ViewGroup;

    .line 140
    if-nez p1, :cond_8

    .line 142
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 144
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 146
    return-object v0

    .line 147
    :cond_6
    if-nez p1, :cond_7

    .line 149
    iget p1, v0, Landroidx/transition/Visibility$d;->d:I

    .line 151
    if-nez p1, :cond_7

    .line 153
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 155
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 157
    return-object v0

    .line 158
    :cond_7
    if-nez p2, :cond_8

    .line 160
    iget p1, v0, Landroidx/transition/Visibility$d;->c:I

    .line 162
    if-nez p1, :cond_8

    .line 164
    iput-boolean v1, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 166
    iput-boolean v2, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 168
    :cond_8
    :goto_2
    return-object v0
.end method


# virtual methods
.method public P0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/transition/Visibility;->F2:I

    .line 3
    return v0
.end method

.method public R0(Landroidx/transition/g0;)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 7
    const-string v2, "android:visibility:visibility"

    .line 9
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Integer;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 18
    move-result v1

    .line 19
    iget-object p1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 21
    const-string v2, "android:visibility:parent"

    .line 23
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/view/View;

    .line 29
    if-nez v1, :cond_1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_1
    return v0
.end method

.method public S0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public T0(Landroid/view/ViewGroup;Landroidx/transition/g0;ILandroidx/transition/g0;I)Landroid/animation/Animator;
    .locals 1

    .prologue
    .line 1
    iget p3, p0, Landroidx/transition/Visibility;->F2:I

    .line 3
    const/4 p5, 0x1

    .line 4
    and-int/2addr p3, p5

    .line 5
    if-ne p3, p5, :cond_2

    .line 7
    if-nez p4, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-nez p2, :cond_1

    .line 12
    iget-object p3, p4, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 14
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 17
    move-result-object p3

    .line 18
    check-cast p3, Landroid/view/View;

    .line 20
    const/4 p5, 0x0

    .line 21
    invoke-virtual {p0, p3, p5}, Landroidx/transition/Transition;->P(Landroid/view/View;Z)Landroidx/transition/g0;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, p3, p5}, Landroidx/transition/Transition;->c0(Landroid/view/View;Z)Landroidx/transition/g0;

    .line 28
    move-result-object p3

    .line 29
    invoke-direct {p0, v0, p3}, Landroidx/transition/Visibility;->Q0(Landroidx/transition/g0;Landroidx/transition/g0;)Landroidx/transition/Visibility$d;

    .line 32
    move-result-object p3

    .line 33
    iget-boolean p3, p3, Landroidx/transition/Visibility$d;->a:Z

    .line 35
    if-eqz p3, :cond_1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object p3, p4, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 40
    invoke-virtual {p0, p1, p3, p2, p4}, Landroidx/transition/Visibility;->S0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;

    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 46
    return-object p1
.end method

.method public U0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public V0(Landroid/view/ViewGroup;Landroidx/transition/g0;ILandroidx/transition/g0;I)Landroid/animation/Animator;
    .locals 9

    .prologue
    .line 1
    iget p3, p0, Landroidx/transition/Visibility;->F2:I

    .line 3
    const/4 v0, 0x2

    .line 4
    and-int/2addr p3, v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p3, v0, :cond_0

    .line 8
    goto/16 :goto_6

    .line 10
    :cond_0
    if-nez p2, :cond_1

    .line 12
    goto/16 :goto_6

    .line 14
    :cond_1
    iget-object p3, p2, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 16
    if-eqz p4, :cond_2

    .line 18
    iget-object v2, p4, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 20
    goto :goto_0

    .line 21
    :cond_2
    move-object v2, v1

    .line 22
    :goto_0
    sget v3, Landroidx/transition/p$a;->e:I

    .line 24
    invoke-virtual {p3, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroid/view/View;

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x1

    .line 32
    if-eqz v3, :cond_3

    .line 34
    move-object v2, v1

    .line 35
    move v6, v5

    .line 36
    goto/16 :goto_5

    .line 38
    :cond_3
    if-eqz v2, :cond_7

    .line 40
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 43
    move-result-object v3

    .line 44
    if-nez v3, :cond_4

    .line 46
    goto :goto_2

    .line 47
    :cond_4
    const/4 v3, 0x4

    .line 48
    if-ne p5, v3, :cond_5

    .line 50
    goto :goto_1

    .line 51
    :cond_5
    if-ne p3, v2, :cond_6

    .line 53
    :goto_1
    move-object v3, v2

    .line 54
    move v6, v4

    .line 55
    move-object v2, v1

    .line 56
    goto :goto_3

    .line 57
    :cond_6
    move-object v2, v1

    .line 58
    move-object v3, v2

    .line 59
    move v6, v5

    .line 60
    goto :goto_3

    .line 61
    :cond_7
    :goto_2
    if-eqz v2, :cond_6

    .line 63
    move-object v3, v1

    .line 64
    move v6, v4

    .line 65
    :goto_3
    if-eqz v6, :cond_9

    .line 67
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 70
    move-result-object v6

    .line 71
    if-nez v6, :cond_8

    .line 73
    goto :goto_4

    .line 74
    :cond_8
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 77
    move-result-object v6

    .line 78
    instance-of v6, v6, Landroid/view/View;

    .line 80
    if-eqz v6, :cond_9

    .line 82
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 85
    move-result-object v6

    .line 86
    check-cast v6, Landroid/view/View;

    .line 88
    invoke-virtual {p0, v6, v5}, Landroidx/transition/Transition;->c0(Landroid/view/View;Z)Landroidx/transition/g0;

    .line 91
    move-result-object v7

    .line 92
    invoke-virtual {p0, v6, v5}, Landroidx/transition/Transition;->P(Landroid/view/View;Z)Landroidx/transition/g0;

    .line 95
    move-result-object v8

    .line 96
    invoke-direct {p0, v7, v8}, Landroidx/transition/Visibility;->Q0(Landroidx/transition/g0;Landroidx/transition/g0;)Landroidx/transition/Visibility$d;

    .line 99
    move-result-object v7

    .line 100
    iget-boolean v7, v7, Landroidx/transition/Visibility$d;->a:Z

    .line 102
    if-nez v7, :cond_a

    .line 104
    invoke-static {p1, p3, v6}, Landroidx/transition/f0;->a(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)Landroid/view/View;

    .line 107
    move-result-object v2

    .line 108
    :cond_9
    move-object v6, v3

    .line 109
    move-object v3, v2

    .line 110
    move-object v2, v6

    .line 111
    move v6, v4

    .line 112
    goto :goto_5

    .line 113
    :cond_a
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 116
    move-result v7

    .line 117
    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 120
    move-result-object v6

    .line 121
    if-nez v6, :cond_9

    .line 123
    const/4 v6, -0x1

    .line 124
    if-eq v7, v6, :cond_9

    .line 126
    invoke-virtual {p1, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    move-result-object v6

    .line 130
    if-eqz v6, :cond_9

    .line 132
    iget-boolean v6, p0, Landroidx/transition/Transition;->w:Z

    .line 134
    if-eqz v6, :cond_9

    .line 136
    :goto_4
    move-object v2, v3

    .line 137
    move v6, v4

    .line 138
    move-object v3, p3

    .line 139
    :goto_5
    if-eqz v3, :cond_e

    .line 141
    if-nez v6, :cond_b

    .line 143
    iget-object p5, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 145
    const-string v1, "android:visibility:screenLocation"

    .line 147
    invoke-interface {p5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    move-result-object p5

    .line 151
    check-cast p5, [I

    .line 153
    aget v1, p5, v4

    .line 155
    aget p5, p5, v5

    .line 157
    new-array v0, v0, [I

    .line 159
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 162
    aget v2, v0, v4

    .line 164
    sub-int/2addr v1, v2

    .line 165
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 168
    move-result v2

    .line 169
    sub-int/2addr v1, v2

    .line 170
    invoke-virtual {v3, v1}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 173
    aget v0, v0, v5

    .line 175
    sub-int/2addr p5, v0

    .line 176
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 179
    move-result v0

    .line 180
    sub-int/2addr p5, v0

    .line 181
    invoke-virtual {v3, p5}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 184
    invoke-static {p1, v3}, Landroidx/core/view/y1;->g(Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 187
    :cond_b
    invoke-virtual {p0, p1, v3, p2, p4}, Landroidx/transition/Visibility;->U0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;

    .line 190
    move-result-object p2

    .line 191
    if-nez v6, :cond_d

    .line 193
    if-nez p2, :cond_c

    .line 195
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 198
    move-result-object p1

    .line 199
    invoke-virtual {p1, v3}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 202
    return-object p2

    .line 203
    :cond_c
    sget p4, Landroidx/transition/p$a;->e:I

    .line 205
    invoke-virtual {p3, p4, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 208
    new-instance p4, Landroidx/transition/Visibility$c;

    .line 210
    invoke-direct {p4, p0, p1, v3, p3}, Landroidx/transition/Visibility$c;-><init>(Landroidx/transition/Visibility;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V

    .line 213
    invoke-virtual {p2, p4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 216
    invoke-virtual {p2, p4}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 219
    invoke-virtual {p0}, Landroidx/transition/Transition;->T()Landroidx/transition/Transition;

    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {p1, p4}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 226
    :cond_d
    return-object p2

    .line 227
    :cond_e
    if-eqz v2, :cond_10

    .line 229
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 232
    move-result p3

    .line 233
    invoke-static {v2, v4}, Landroidx/transition/l0;->g(Landroid/view/View;I)V

    .line 236
    invoke-virtual {p0, p1, v2, p2, p4}, Landroidx/transition/Visibility;->U0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;

    .line 239
    move-result-object p1

    .line 240
    if-eqz p1, :cond_f

    .line 242
    new-instance p2, Landroidx/transition/Visibility$a;

    .line 244
    invoke-direct {p2, v2, p5, v5}, Landroidx/transition/Visibility$a;-><init>(Landroid/view/View;IZ)V

    .line 247
    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 250
    invoke-virtual {p0}, Landroidx/transition/Transition;->T()Landroidx/transition/Transition;

    .line 253
    move-result-object p3

    .line 254
    invoke-virtual {p3, p2}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 257
    return-object p1

    .line 258
    :cond_f
    invoke-static {v2, p3}, Landroidx/transition/l0;->g(Landroid/view/View;I)V

    .line 261
    return-object p1

    .line 262
    :cond_10
    :goto_6
    return-object v1
.end method

.method public X0(I)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 v0, p1, -0x4

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput p1, p0, Landroidx/transition/Visibility;->F2:I

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string v0, "Only MODE_IN and MODE_OUT flags are allowed"

    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw p1
.end method

.method public b0()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/transition/Visibility;->L2:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public f0(Landroidx/transition/g0;Landroidx/transition/g0;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    if-nez p2, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    if-eqz p2, :cond_1

    .line 11
    iget-object v1, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 13
    const-string v2, "android:visibility:visibility"

    .line 15
    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    iget-object v3, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 21
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    move-result v2

    .line 25
    if-eq v1, v2, :cond_1

    .line 27
    return v0

    .line 28
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/transition/Visibility;->Q0(Landroidx/transition/g0;Landroidx/transition/g0;)Landroidx/transition/Visibility$d;

    .line 31
    move-result-object p1

    .line 32
    iget-boolean p2, p1, Landroidx/transition/Visibility$d;->a:Z

    .line 34
    if-eqz p2, :cond_3

    .line 36
    iget p2, p1, Landroidx/transition/Visibility$d;->c:I

    .line 38
    if-eqz p2, :cond_2

    .line 40
    iget p1, p1, Landroidx/transition/Visibility$d;->d:I

    .line 42
    if-nez p1, :cond_3

    .line 44
    :cond_2
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_3
    return v0
.end method

.method public l(Landroidx/transition/g0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/transition/Visibility;->O0(Landroidx/transition/g0;)V

    .line 4
    return-void
.end method

.method public o(Landroidx/transition/g0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/transition/Visibility;->O0(Landroidx/transition/g0;)V

    .line 4
    return-void
.end method

.method public s(Landroid/view/ViewGroup;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0, p2, p3}, Landroidx/transition/Visibility;->Q0(Landroidx/transition/g0;Landroidx/transition/g0;)Landroidx/transition/Visibility$d;

    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, v0, Landroidx/transition/Visibility$d;->a:Z

    .line 7
    if-eqz v1, :cond_2

    .line 9
    iget-object v1, v0, Landroidx/transition/Visibility$d;->e:Landroid/view/ViewGroup;

    .line 11
    if-nez v1, :cond_0

    .line 13
    iget-object v1, v0, Landroidx/transition/Visibility$d;->f:Landroid/view/ViewGroup;

    .line 15
    if-eqz v1, :cond_2

    .line 17
    :cond_0
    iget-boolean v1, v0, Landroidx/transition/Visibility$d;->b:Z

    .line 19
    if-eqz v1, :cond_1

    .line 21
    iget v5, v0, Landroidx/transition/Visibility$d;->c:I

    .line 23
    iget v7, v0, Landroidx/transition/Visibility$d;->d:I

    .line 25
    move-object v2, p0

    .line 26
    move-object v3, p1

    .line 27
    move-object v4, p2

    .line 28
    move-object v6, p3

    .line 29
    invoke-virtual/range {v2 .. v7}, Landroidx/transition/Visibility;->T0(Landroid/view/ViewGroup;Landroidx/transition/g0;ILandroidx/transition/g0;I)Landroid/animation/Animator;

    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    move-object v1, p1

    .line 35
    move-object v2, p2

    .line 36
    move-object v4, p3

    .line 37
    iget v3, v0, Landroidx/transition/Visibility$d;->c:I

    .line 39
    iget v5, v0, Landroidx/transition/Visibility$d;->d:I

    .line 41
    move-object v0, p0

    .line 42
    invoke-virtual/range {v0 .. v5}, Landroidx/transition/Visibility;->V0(Landroid/view/ViewGroup;Landroidx/transition/g0;ILandroidx/transition/g0;I)Landroid/animation/Animator;

    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method
