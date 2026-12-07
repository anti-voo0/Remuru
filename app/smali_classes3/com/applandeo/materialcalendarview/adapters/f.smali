.class Lcom/applandeo/materialcalendarview/adapters/f;
.super Landroid/widget/ArrayAdapter;
.source "CalendarDayAdapter.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/widget/ArrayAdapter<",
        "Ljava/util/Date;",
        ">;"
    }
.end annotation


# instance fields
.field private a:Lcom/applandeo/materialcalendarview/adapters/g;

.field private b:Landroid/view/LayoutInflater;

.field private c:I

.field private d:Ljava/util/Calendar;

.field private e:Lz4/f;


# direct methods
.method constructor <init>(Lcom/applandeo/materialcalendarview/adapters/g;Landroid/content/Context;Lz4/f;Ljava/util/ArrayList;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/applandeo/materialcalendarview/adapters/g;",
            "Landroid/content/Context;",
            "Lz4/f;",
            "Ljava/util/ArrayList<",
            "Ljava/util/Date;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3}, Lz4/f;->z()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, p2, v0, p4}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 8
    invoke-static {}, Lz4/i;->c()Ljava/util/Calendar;

    .line 11
    move-result-object p4

    .line 12
    iput-object p4, p0, Lcom/applandeo/materialcalendarview/adapters/f;->d:Ljava/util/Calendar;

    .line 14
    iput-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->a:Lcom/applandeo/materialcalendarview/adapters/g;

    .line 16
    iput-object p3, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 18
    if-gez p5, :cond_0

    .line 20
    const/16 p5, 0xb

    .line 22
    :cond_0
    iput p5, p0, Lcom/applandeo/materialcalendarview/adapters/f;->c:I

    .line 24
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->b:Landroid/view/LayoutInflater;

    .line 30
    return-void
.end method

.method public static synthetic a(Landroid/widget/TextView;Lz4/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Lz4/p;->c(Landroid/view/View;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/util/Calendar;Lcom/applandeo/materialcalendarview/m;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/applandeo/materialcalendarview/m;->a()Ljava/util/Calendar;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static synthetic c(Ljava/util/Calendar;Lz4/p;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lz4/p;->a()Ljava/util/Calendar;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static synthetic d(Lcom/applandeo/materialcalendarview/adapters/f;Landroid/widget/ImageView;Ljava/util/Calendar;Lcom/applandeo/materialcalendarview/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/applandeo/materialcalendarview/adapters/f;->j(Landroid/widget/ImageView;Ljava/util/Calendar;Lcom/applandeo/materialcalendarview/m;)V

    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/applandeo/materialcalendarview/adapters/f;Lz4/p;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/applandeo/materialcalendarview/adapters/f;->k(Lz4/p;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private f(Ljava/util/Calendar;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 3
    invoke-virtual {v0}, Lz4/f;->o()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Lz4/i;->b(Ljava/util/List;Ljava/util/Calendar;)Z

    .line 10
    move-result p1

    .line 11
    xor-int/lit8 p1, p1, 0x1

    .line 13
    return p1
.end method

.method private g(Ljava/util/Calendar;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p1, v0}, Ljava/util/Calendar;->get(I)I

    .line 5
    move-result p1

    .line 6
    iget v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->c:I

    .line 8
    if-ne p1, v0, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method private h(Ljava/util/Calendar;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 3
    invoke-static {p1, v0}, Lz4/n;->d(Ljava/util/Calendar;Lz4/f;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method private i(Ljava/util/Calendar;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 3
    invoke-virtual {v0}, Lz4/f;->j()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-virtual {p1, v0}, Ljava/util/Calendar;->get(I)I

    .line 13
    move-result v0

    .line 14
    iget v1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->c:I

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->a:Lcom/applandeo/materialcalendarview/adapters/g;

    .line 20
    invoke-virtual {v0}, Lcom/applandeo/materialcalendarview/adapters/g;->x()Ljava/util/List;

    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lz4/p;

    .line 26
    invoke-direct {v1, p1}, Lz4/p;-><init>(Ljava/util/Calendar;)V

    .line 29
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 35
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return p1
.end method

.method private synthetic j(Landroid/widget/ImageView;Ljava/util/Calendar;Lcom/applandeo/materialcalendarview/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p3}, Lcom/applandeo/materialcalendarview/m;->b()Ljava/lang/Object;

    .line 4
    move-result-object p3

    .line 5
    invoke-static {p1, p3}, Lz4/o;->a(Landroid/widget/ImageView;Ljava/lang/Object;)V

    .line 8
    invoke-direct {p0, p2}, Lcom/applandeo/materialcalendarview/adapters/f;->g(Ljava/util/Calendar;)Z

    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_1

    .line 14
    invoke-direct {p0, p2}, Lcom/applandeo/materialcalendarview/adapters/f;->f(Ljava/util/Calendar;)Z

    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    :goto_0
    const p2, 0x3df5c28f    # 0.12f

    .line 25
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 28
    return-void
.end method

.method private synthetic k(Lz4/p;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lz4/p;->a()Ljava/util/Calendar;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/applandeo/materialcalendarview/adapters/f;->m(Ljava/util/Calendar;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private l(Landroid/widget/ImageView;Ljava/util/Calendar;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 3
    invoke-virtual {v0}, Lz4/f;->q()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 11
    invoke-virtual {v0}, Lz4/f;->r()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 20
    invoke-virtual {v0}, Lz4/f;->q()Ljava/util/List;

    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/annimon/stream/p;->K0(Ljava/lang/Iterable;)Lcom/annimon/stream/p;

    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/applandeo/materialcalendarview/adapters/d;

    .line 30
    invoke-direct {v1, p2}, Lcom/applandeo/materialcalendarview/adapters/d;-><init>(Ljava/util/Calendar;)V

    .line 33
    invoke-virtual {v0, v1}, Lcom/annimon/stream/p;->x(Lcom/annimon/stream/function/z0;)Lcom/annimon/stream/p;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/annimon/stream/p;->C()Lcom/annimon/stream/j;

    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Lcom/applandeo/materialcalendarview/adapters/e;

    .line 43
    invoke-direct {v1, p0, p1, p2}, Lcom/applandeo/materialcalendarview/adapters/e;-><init>(Lcom/applandeo/materialcalendarview/adapters/f;Landroid/widget/ImageView;Ljava/util/Calendar;)V

    .line 46
    invoke-virtual {v0, v1}, Lcom/annimon/stream/j;->d(Lcom/annimon/stream/function/h;)Lcom/annimon/stream/j;

    .line 49
    return-void

    .line 50
    :cond_1
    :goto_0
    const/16 p2, 0x8

    .line 52
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 55
    return-void
.end method

.method private m(Ljava/util/Calendar;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 3
    invoke-virtual {v0}, Lz4/f;->C()Ljava/util/Calendar;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 11
    invoke-virtual {v0}, Lz4/f;->C()Ljava/util/Calendar;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/util/Calendar;->before(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 23
    invoke-virtual {v0}, Lz4/f;->A()Ljava/util/Calendar;

    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_2

    .line 29
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 31
    invoke-virtual {v0}, Lz4/f;->A()Ljava/util/Calendar;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Ljava/util/Calendar;->after(Ljava/lang/Object;)Z

    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1
.end method

.method private n(Landroid/view/View;Landroid/view/View;Landroid/widget/TextView;Ljava/util/Calendar;)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0, p4}, Lcom/applandeo/materialcalendarview/adapters/f;->g(Ljava/util/Calendar;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 10
    invoke-virtual {p1}, Lz4/f;->h()I

    .line 13
    move-result p1

    .line 14
    sget p2, Lcom/applandeo/materialcalendarview/n$g;->v0:I

    .line 16
    invoke-static {p3, p1, v1, p2}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 19
    return-void

    .line 20
    :cond_0
    invoke-direct {p0, p4}, Lcom/applandeo/materialcalendarview/adapters/f;->m(Ljava/util/Calendar;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 28
    invoke-virtual {p1}, Lz4/f;->l()I

    .line 31
    move-result p1

    .line 32
    sget p2, Lcom/applandeo/materialcalendarview/n$g;->v0:I

    .line 34
    invoke-static {p3, p1, v1, p2}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 37
    return-void

    .line 38
    :cond_1
    invoke-direct {p0, p4}, Lcom/applandeo/materialcalendarview/adapters/f;->i(Ljava/util/Calendar;)Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_6

    .line 44
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->a:Lcom/applandeo/materialcalendarview/adapters/g;

    .line 46
    invoke-virtual {v0}, Lcom/applandeo/materialcalendarview/adapters/g;->x()Ljava/util/List;

    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0}, Lcom/annimon/stream/p;->K0(Ljava/lang/Iterable;)Lcom/annimon/stream/p;

    .line 53
    move-result-object v0

    .line 54
    new-instance v2, Lcom/applandeo/materialcalendarview/adapters/a;

    .line 56
    invoke-direct {v2, p4}, Lcom/applandeo/materialcalendarview/adapters/a;-><init>(Ljava/util/Calendar;)V

    .line 59
    invoke-virtual {v0, v2}, Lcom/annimon/stream/p;->x(Lcom/annimon/stream/function/z0;)Lcom/annimon/stream/p;

    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/annimon/stream/p;->C()Lcom/annimon/stream/j;

    .line 66
    move-result-object v0

    .line 67
    new-instance v2, Lcom/applandeo/materialcalendarview/adapters/b;

    .line 69
    invoke-direct {v2, p3}, Lcom/applandeo/materialcalendarview/adapters/b;-><init>(Landroid/widget/TextView;)V

    .line 72
    invoke-virtual {v0, v2}, Lcom/annimon/stream/j;->i(Lcom/annimon/stream/function/h;)V

    .line 75
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->b:Landroid/view/LayoutInflater;

    .line 77
    invoke-virtual {v0}, Landroid/view/LayoutInflater;->getContext()Landroid/content/Context;

    .line 80
    move-result-object v0

    .line 81
    sget v2, Lcom/applandeo/materialcalendarview/n$h;->b:I

    .line 83
    invoke-static {v0, v2}, Landroidx/core/content/res/i;->j(Landroid/content/Context;I)Landroid/graphics/Typeface;

    .line 86
    move-result-object v0

    .line 87
    iget-object v2, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 89
    invoke-virtual {v2}, Lz4/f;->j()I

    .line 92
    move-result v2

    .line 93
    const/4 v3, 0x3

    .line 94
    if-eq v2, v3, :cond_2

    .line 96
    const/4 v3, 0x4

    .line 97
    if-eq v2, v3, :cond_2

    .line 99
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 101
    invoke-static {p3, p1, v0}, Lz4/k;->j(Landroid/widget/TextView;Lz4/f;Landroid/graphics/Typeface;)V

    .line 104
    return-void

    .line 105
    :cond_2
    iget-object v2, p0, Lcom/applandeo/materialcalendarview/adapters/f;->a:Lcom/applandeo/materialcalendarview/adapters/g;

    .line 107
    invoke-virtual {v2}, Lcom/applandeo/materialcalendarview/adapters/g;->x()Ljava/util/List;

    .line 110
    move-result-object v2

    .line 111
    invoke-static {v2}, Lcom/annimon/stream/p;->K0(Ljava/lang/Iterable;)Lcom/annimon/stream/p;

    .line 114
    move-result-object v2

    .line 115
    new-instance v3, Lcom/applandeo/materialcalendarview/adapters/c;

    .line 117
    invoke-direct {v3, p0}, Lcom/applandeo/materialcalendarview/adapters/c;-><init>(Lcom/applandeo/materialcalendarview/adapters/f;)V

    .line 120
    invoke-virtual {v2, v3}, Lcom/annimon/stream/p;->x(Lcom/annimon/stream/function/z0;)Lcom/annimon/stream/p;

    .line 123
    move-result-object v2

    .line 124
    new-instance v3, Lcom/applandeo/materialcalendarview/e;

    .line 126
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 129
    invoke-static {v3}, Lcom/annimon/stream/c;->h(Lcom/annimon/stream/function/q;)Lcom/annimon/stream/c;

    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v2, v3}, Lcom/annimon/stream/p;->u2(Ljava/util/Comparator;)Lcom/annimon/stream/p;

    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v2}, Lcom/annimon/stream/p;->Z2()Ljava/util/List;

    .line 140
    move-result-object v2

    .line 141
    check-cast v2, Ljava/util/ArrayList;

    .line 143
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 146
    move-result v3

    .line 147
    const/4 v4, 0x1

    .line 148
    if-gt v3, v4, :cond_3

    .line 150
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 152
    invoke-static {p3, p1, v0}, Lz4/k;->j(Landroid/widget/TextView;Lz4/f;Landroid/graphics/Typeface;)V

    .line 155
    return-void

    .line 156
    :cond_3
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Lz4/p;

    .line 162
    invoke-virtual {v1}, Lz4/p;->a()Ljava/util/Calendar;

    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1, p4}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    .line 169
    move-result v1

    .line 170
    if-eqz v1, :cond_4

    .line 172
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 174
    invoke-virtual {p1}, Lz4/f;->V()I

    .line 177
    move-result p1

    .line 178
    invoke-virtual {p2, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 181
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 183
    invoke-static {p3, p1, v0}, Lz4/k;->j(Landroid/widget/TextView;Lz4/f;Landroid/graphics/Typeface;)V

    .line 186
    return-void

    .line 187
    :cond_4
    invoke-static {v2, v4}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 190
    move-result-object v1

    .line 191
    check-cast v1, Lz4/p;

    .line 193
    invoke-virtual {v1}, Lz4/p;->a()Ljava/util/Calendar;

    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {v1, p4}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    .line 200
    move-result p4

    .line 201
    if-eqz p4, :cond_5

    .line 203
    iget-object p2, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 205
    invoke-virtual {p2}, Lz4/f;->V()I

    .line 208
    move-result p2

    .line 209
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 212
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 214
    invoke-static {p3, p1, v0}, Lz4/k;->j(Landroid/widget/TextView;Lz4/f;Landroid/graphics/Typeface;)V

    .line 217
    return-void

    .line 218
    :cond_5
    iget-object p4, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 220
    invoke-virtual {p4}, Lz4/f;->V()I

    .line 223
    move-result p4

    .line 224
    invoke-virtual {p1, p4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 227
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 229
    invoke-virtual {p1}, Lz4/f;->V()I

    .line 232
    move-result p1

    .line 233
    invoke-virtual {p2, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 236
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 238
    invoke-static {p3, p1, v0}, Lz4/k;->k(Landroid/widget/TextView;Lz4/f;Landroid/graphics/Typeface;)V

    .line 241
    return-void

    .line 242
    :cond_6
    invoke-static {}, Lz4/i;->c()Ljava/util/Calendar;

    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1, p4}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    .line 249
    move-result p1

    .line 250
    invoke-direct {p0, p4}, Lcom/applandeo/materialcalendarview/adapters/f;->f(Ljava/util/Calendar;)Z

    .line 253
    move-result p2

    .line 254
    if-nez p2, :cond_7

    .line 256
    if-nez p1, :cond_7

    .line 258
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 260
    invoke-virtual {p1}, Lz4/f;->p()I

    .line 263
    move-result p1

    .line 264
    sget p2, Lcom/applandeo/materialcalendarview/n$g;->v0:I

    .line 266
    invoke-static {p3, p1, v1, p2}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 269
    return-void

    .line 270
    :cond_7
    invoke-direct {p0, p4}, Lcom/applandeo/materialcalendarview/adapters/f;->h(Ljava/util/Calendar;)Z

    .line 273
    move-result p1

    .line 274
    if-eqz p1, :cond_8

    .line 276
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->d:Ljava/util/Calendar;

    .line 278
    iget-object p2, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 280
    invoke-static {p4, p1, p3, p2}, Lz4/k;->b(Ljava/util/Calendar;Ljava/util/Calendar;Landroid/widget/TextView;Lz4/f;)V

    .line 283
    return-void

    .line 284
    :cond_8
    iget-object p1, p0, Lcom/applandeo/materialcalendarview/adapters/f;->d:Ljava/util/Calendar;

    .line 286
    iget-object p2, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 288
    invoke-static {p4, p1, p3, p2}, Lz4/k;->b(Ljava/util/Calendar;Ljava/util/Calendar;Landroid/widget/TextView;Lz4/f;)V

    .line 291
    return-void
.end method


# virtual methods
.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 4
    .param p3    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    iget-object p2, p0, Lcom/applandeo/materialcalendarview/adapters/f;->b:Landroid/view/LayoutInflater;

    .line 5
    iget-object v0, p0, Lcom/applandeo/materialcalendarview/adapters/f;->e:Lz4/f;

    .line 7
    invoke-virtual {v0}, Lz4/f;->z()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p2, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    move-result-object p2

    .line 16
    :cond_0
    sget p3, Lcom/applandeo/materialcalendarview/n$i;->G1:I

    .line 18
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    move-result-object p3

    .line 22
    sget v0, Lcom/applandeo/materialcalendarview/n$i;->F1:I

    .line 24
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    move-result-object v0

    .line 28
    sget v1, Lcom/applandeo/materialcalendarview/n$i;->N:I

    .line 30
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroid/widget/TextView;

    .line 36
    sget v2, Lcom/applandeo/materialcalendarview/n$i;->M:I

    .line 38
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Landroid/widget/ImageView;

    .line 44
    new-instance v3, Ljava/util/GregorianCalendar;

    .line 46
    invoke-direct {v3}, Ljava/util/GregorianCalendar;-><init>()V

    .line 49
    invoke-interface {p0, p1}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Ljava/util/Date;

    .line 55
    invoke-virtual {v3, p1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 58
    if-eqz v2, :cond_1

    .line 60
    invoke-direct {p0, v2, v3}, Lcom/applandeo/materialcalendarview/adapters/f;->l(Landroid/widget/ImageView;Ljava/util/Calendar;)V

    .line 63
    :cond_1
    invoke-direct {p0, p3, v0, v1, v3}, Lcom/applandeo/materialcalendarview/adapters/f;->n(Landroid/view/View;Landroid/view/View;Landroid/widget/TextView;Ljava/util/Calendar;)V

    .line 66
    const/4 p1, 0x5

    .line 67
    invoke-virtual {v3, p1}, Ljava/util/Calendar;->get(I)I

    .line 70
    move-result p1

    .line 71
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 78
    return-object p2
.end method
